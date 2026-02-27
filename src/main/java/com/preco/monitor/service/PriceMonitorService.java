package com.preco.monitor.service;

import com.preco.monitor.model.NotificationChannel;
import com.preco.monitor.model.PriceHistory;
import com.preco.monitor.model.ProductTarget;
import com.preco.monitor.repository.PriceHistoryRepository;
import com.preco.monitor.repository.ProductTargetRepository;
import com.preco.monitor.service.notification.DiscordNotificationService;
import com.preco.monitor.service.notification.EmailNotificationService;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class PriceMonitorService {

    private static final Logger log = LoggerFactory.getLogger(PriceMonitorService.class);

    private final ProductTargetRepository targetRepository;
    private final PriceHistoryRepository historyRepository;
    private final PriceScraperService scraperService;
    private final EmailNotificationService emailNotificationService;
    private final DiscordNotificationService discordNotificationService;
    private final Executor virtualThreadExecutor;

    public PriceMonitorService(ProductTargetRepository targetRepository,
                               PriceHistoryRepository historyRepository,
                               PriceScraperService scraperService,
                               EmailNotificationService emailNotificationService,
                               DiscordNotificationService discordNotificationService,
                               @Qualifier("virtualThreadExecutor") Executor virtualThreadExecutor) {
        this.targetRepository = targetRepository;
        this.historyRepository = historyRepository;
        this.scraperService = scraperService;
        this.emailNotificationService = emailNotificationService;
        this.discordNotificationService = discordNotificationService;
        this.virtualThreadExecutor = virtualThreadExecutor;
    }

    @Scheduled(fixedDelayString = "${monitor.fixed-delay-ms:60000}")
    public void monitorPrices() {
        List<ProductTarget> activeTargets = targetRepository.findByActiveTrue();
        activeTargets.forEach(target -> CompletableFuture.runAsync(() -> checkTarget(target), virtualThreadExecutor));
    }

    public void checkNow(Long targetId) {
        ProductTarget target = targetRepository.findById(targetId).orElseThrow();
        checkTarget(target);
    }

    private void checkTarget(ProductTarget target) {
        try {
            BigDecimal currentPrice = scraperService.scrapePrice(target.getUrl(), target.getCssSelector());
            persistHistory(target, currentPrice);
            notifyIfPriceDropped(target, currentPrice);
            target.setLastKnownPrice(currentPrice);
            targetRepository.save(target);
        } catch (IOException | IllegalArgumentException e) {
            log.warn("Erro ao processar target {} ({})", target.getId(), target.getName(), e);
        }
    }

    private void persistHistory(ProductTarget target, BigDecimal currentPrice) {
        PriceHistory history = new PriceHistory();
        history.setTarget(target);
        history.setObservedPrice(currentPrice);
        history.setCheckedAt(OffsetDateTime.now());
        historyRepository.save(history);
    }

    private void notifyIfPriceDropped(ProductTarget target, BigDecimal currentPrice) {
        if (currentPrice.compareTo(target.getAlertPrice()) > 0) {
            return;
        }

        NotificationChannel channel = target.getNotificationChannel();
        if (channel == NotificationChannel.EMAIL || channel == NotificationChannel.BOTH) {
            emailNotificationService.notifyPriceDrop(target, currentPrice);
        }
        if (channel == NotificationChannel.DISCORD || channel == NotificationChannel.BOTH) {
            discordNotificationService.notifyPriceDrop(target, currentPrice);
        }
    }
}
