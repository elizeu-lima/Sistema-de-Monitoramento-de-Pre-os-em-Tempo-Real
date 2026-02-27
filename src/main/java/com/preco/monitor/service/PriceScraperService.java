package com.preco.monitor.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class PriceScraperService {

    private static final Pattern PRICE_PATTERN = Pattern.compile("(\\d+[\\d.,]*)");

    @Cacheable("pageHtml")
    public String fetchPage(String url) throws IOException {
        return Jsoup.connect(url)
                .userAgent("Mozilla/5.0 (PriceMonitorBot)")
                .timeout(15_000)
                .get()
                .html();
    }

    public BigDecimal scrapePrice(String url, String cssSelector) throws IOException {
        String html = fetchPage(url);
        Document document = Jsoup.parse(html);
        String rawPrice = document.select(cssSelector).first() != null
                ? document.select(cssSelector).first().text()
                : "";

        return parsePrice(rawPrice);
    }

    BigDecimal parsePrice(String rawPrice) {
        String sanitized = rawPrice == null ? "" : rawPrice.replaceAll("[^0-9,\\.]", "");
        Matcher matcher = PRICE_PATTERN.matcher(sanitized);
        if (!matcher.find()) {
            throw new IllegalArgumentException("Não foi possível interpretar preço: " + rawPrice);
        }

        String numeric = matcher.group(1);
        if (numeric.contains(",") && numeric.contains(".")) {
            numeric = numeric.replace(".", "").replace(",", ".");
        } else if (numeric.chars().filter(ch -> ch == ',').count() == 1 && !numeric.contains(".")) {
            numeric = numeric.replace(",", ".");
        }

        return new BigDecimal(numeric);
    }
}
