package com.preco.monitor.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class PriceScraperServiceTest {

    private final PriceScraperService service = new PriceScraperService();

    @Test
    void shouldParseBrazilianFormattedPrice() {
        BigDecimal value = service.parsePrice("R$ 3.499,90");
        assertEquals(new BigDecimal("3499.90"), value);
    }

    @Test
    void shouldParseSimpleDecimalPrice() {
        BigDecimal value = service.parsePrice("199.99");
        assertEquals(new BigDecimal("199.99"), value);
    }
}
