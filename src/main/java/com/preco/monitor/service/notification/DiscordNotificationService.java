package com.preco.monitor.service.notification;

import com.preco.monitor.model.ProductTarget;
import java.math.BigDecimal;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.client.RestClient;

@Service
public class DiscordNotificationService {

    private static final Logger log = LoggerFactory.getLogger(DiscordNotificationService.class);
    private final RestClient restClient = RestClient.create();

    public void notifyPriceDrop(ProductTarget target, BigDecimal currentPrice) {
        if (!StringUtils.hasText(target.getDiscordWebhookUrl())) {
            return;
        }

        String content = "🔻 **Preço caiu!**\n"
                + "Produto: **" + target.getName() + "**\n"
                + "Atual: **" + currentPrice + " " + target.getCurrency() + "**\n"
                + "Alvo: " + target.getAlertPrice() + " " + target.getCurrency() + "\n"
                + target.getUrl();
        try {
            restClient.post()
                    .uri(target.getDiscordWebhookUrl())
                    .body(Map.of("content", content))
                    .retrieve()
                    .toBodilessEntity();
        } catch (Exception e) {
            log.error("Falha ao enviar notificação para Discord do target {}", target.getId(), e);
        }
    }
}
