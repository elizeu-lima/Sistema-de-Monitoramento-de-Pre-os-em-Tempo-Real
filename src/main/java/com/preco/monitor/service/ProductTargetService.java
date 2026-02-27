package com.preco.monitor.service;

import com.preco.monitor.dto.ProductTargetRequest;
import com.preco.monitor.model.NotificationChannel;
import com.preco.monitor.model.ProductTarget;
import com.preco.monitor.repository.ProductTargetRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductTargetService {

    private final ProductTargetRepository repository;

    public ProductTargetService(ProductTargetRepository repository) {
        this.repository = repository;
    }

    public ProductTarget create(ProductTargetRequest request) {
        ProductTarget target = new ProductTarget();
        map(target, request);
        return repository.save(target);
    }

    public List<ProductTarget> listAll() {
        return repository.findAll();
    }

    public ProductTarget update(Long id, ProductTargetRequest request) {
        ProductTarget target = repository.findById(id).orElseThrow();
        map(target, request);
        return repository.save(target);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private void map(ProductTarget target, ProductTargetRequest request) {
        target.setName(request.name());
        target.setUrl(request.url());
        target.setCssSelector(request.cssSelector());
        target.setAlertPrice(request.alertPrice());
        target.setCurrency(request.currency() == null || request.currency().isBlank() ? "BRL" : request.currency());
        target.setNotificationChannel(request.notificationChannel() == null ? NotificationChannel.BOTH : request.notificationChannel());
        target.setEmail(request.email());
        target.setDiscordWebhookUrl(request.discordWebhookUrl());
        target.setActive(request.active());
    }
}
