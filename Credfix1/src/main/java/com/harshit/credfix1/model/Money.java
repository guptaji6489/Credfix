package com.harshit.credfix1.model;

import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter
public final class Money {
    private final BigDecimal amount;

    public Money(BigDecimal amount) {
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public Money add(Money other) {
        return new Money(this.amount.add(other.amount));
    }

    public Money multiply(long value) {
        return new Money(amount.multiply(BigDecimal.valueOf(value)));
    }

    @Override
    public String toString() {
        return "$" + amount;
    }
}