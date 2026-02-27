package com.preco.monitor.service.notification;

import com.preco.monitor.model.ProductTarget;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class EmailNotificationService {

    private static final Logger log = LoggerFactory.getLogger(EmailNotificationService.class);

    private final JavaMailSender mailSender;

    public EmailNotificationService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void notifyPriceDrop(ProductTarget target, BigDecimal currentPrice) {
        if (!StringUtils.hasText(target.getEmail())) {
            return;
        }
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(target.getEmail());
            message.setSubject("🔻 Preço caiu: " + target.getName());
            message.setText("Produto: " + target.getName() + "\nPreço atual: " + currentPrice + " " + target.getCurrency()
                    + "\nPreço alvo: " + target.getAlertPrice() + " " + target.getCurrency()
                    + "\nURL: " + target.getUrl());
            mailSender.send(message);
        } catch (Exception e) {
            log.error("Falha ao enviar e-mail para {}", target.getEmail(), e);
        }
    }
}
