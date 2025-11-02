package com.saucedemo.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.util.Locale;

public class TestUtil {
    private static final Logger log = LoggerFactory.getLogger(TestUtil.class);
    private static final ThreadLocal<BigDecimal> TOTAL = ThreadLocal.withInitial(() -> BigDecimal.ZERO);

    private static BigDecimal parsePrice(String priceText) {
        try {
            String clean = priceText.replace("$", "").trim();
            return new BigDecimal(clean);
        } catch (Exception e) {
            log.error("Failed to parse price: {}", priceText);
            return BigDecimal.ZERO;
        }
    }

    private static String format(BigDecimal value) {
        return NumberFormat.getCurrencyInstance(Locale.US).format(value);
    }

    public static void addToTotal(String price) {
        BigDecimal current = parsePrice(price);
        BigDecimal update = TOTAL.get().add(current);
        TOTAL.set(update);
        log.info("Added {} -> Cart total now: {}", price, format(update));
    }

    public static void subtractPrice(String priceText) {
        BigDecimal current = parsePrice(priceText);
        BigDecimal update = TOTAL.get().subtract(current);
        TOTAL.set(update);
        log.info("Removed {} -> Cart total now: {}", priceText, format(update));
    }

    public static BigDecimal getTotal() {
        return TOTAL.get();
    }

    public static String getFormattedTotal() {
        return format(TOTAL.get());
    }

    public static void reset() {
        TOTAL.set(BigDecimal.ZERO);
        log.info("Cart total reset to $0.00");
    }

    public static BigDecimal estimateTax(String price) {
        final BigDecimal TAX_RATE = new BigDecimal("0.08");
        BigDecimal update = parsePrice(price);
        BigDecimal taxValue = update.multiply(TAX_RATE);
        return taxValue.setScale(2, RoundingMode.HALF_UP);
    }

    public static BigDecimal estimateTax(BigDecimal price) {
        final BigDecimal TAX_RATE = new BigDecimal("0.08");
        BigDecimal taxValue = price.multiply(TAX_RATE);
        return taxValue.setScale(2, RoundingMode.HALF_UP);
    }
}
