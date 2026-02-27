package com.preco.monitor.dto;

import com.preco.monitor.model.NotificationChannel;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record ProductTargetRequest(
        @NotBlank String name,
        @NotBlank String url,
        @NotBlank String cssSelector,
        @NotNull @DecimalMin("0.01") BigDecimal alertPrice,
        String currency,
        NotificationChannel notificationChannel,
        String email,
        String discordWebhookUrl,
        boolean active
) {
}
