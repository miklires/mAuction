package io.github.miklires.mauction;

import java.math.BigDecimal;
import java.math.RoundingMode;

final class Money {
    private Money() {}

    static double round(double value, int fractionDigits) {
        return rounded(amount(value), fractionDigits);
    }

    static double payout(double gross, double taxPercent, int fractionDigits) {
        if (!Double.isFinite(taxPercent)) throw new IllegalArgumentException("Invalid tax percent");
        BigDecimal tax = BigDecimal.valueOf(Math.clamp(taxPercent, 0, 100)).movePointLeft(2);
        return rounded(amount(gross).multiply(BigDecimal.ONE.subtract(tax)), fractionDigits);
    }

    private static BigDecimal amount(double value) {
        if (!Double.isFinite(value) || value < 0) throw new IllegalArgumentException("Invalid money amount");
        return BigDecimal.valueOf(value);
    }

    private static double rounded(BigDecimal value, int fractionDigits) {
        return value.setScale(Math.clamp(fractionDigits, 0, 8), RoundingMode.HALF_UP).doubleValue();
    }
}
