package com.harshit.credfix1.model;

import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class Tier {
    private final long limit;
    private final BigDecimal rate;

    public Tier(long limit, BigDecimal rate) {

        this.limit = limit;
        this.rate = rate;
    }
}