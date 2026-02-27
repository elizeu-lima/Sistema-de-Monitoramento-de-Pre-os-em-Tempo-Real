package com.preco.monitor.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "product_targets")
public class ProductTarget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true, length = 1000)
    private String url;

    @Column(nullable = false)
    private String cssSelector;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal alertPrice;

    @Column(precision = 12, scale = 2)
    private BigDecimal lastKnownPrice;

    @Column(nullable = false)
    private String currency = "BRL";

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationChannel notificationChannel = NotificationChannel.BOTH;

    private String email;

    @Column(length = 1000)
    private String discordWebhookUrl;

    @Column(nullable = false)
    private boolean active = true;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getCssSelector() { return cssSelector; }
    public void setCssSelector(String cssSelector) { this.cssSelector = cssSelector; }
    public BigDecimal getAlertPrice() { return alertPrice; }
    public void setAlertPrice(BigDecimal alertPrice) { this.alertPrice = alertPrice; }
    public BigDecimal getLastKnownPrice() { return lastKnownPrice; }
    public void setLastKnownPrice(BigDecimal lastKnownPrice) { this.lastKnownPrice = lastKnownPrice; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public NotificationChannel getNotificationChannel() { return notificationChannel; }
    public void setNotificationChannel(NotificationChannel notificationChannel) { this.notificationChannel = notificationChannel; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDiscordWebhookUrl() { return discordWebhookUrl; }
    public void setDiscordWebhookUrl(String discordWebhookUrl) { this.discordWebhookUrl = discordWebhookUrl; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
