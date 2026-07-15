package com.harshit.credfix1.pricing;

import com.harshit.credfix1.model.Money;
import com.harshit.credfix1.model.ServiceConfig;

import java.math.BigDecimal;

public class FlatRateStrategy implements PricingStrategy {


    @Override
    public Money calculate(long quantity, ServiceConfig config) {
        BigDecimal total = config.getRate().multiply(BigDecimal.valueOf(quantity));
        return new Money(total);
    }
}