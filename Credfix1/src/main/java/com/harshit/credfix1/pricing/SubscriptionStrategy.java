package com.harshit.credfix1.pricing;

import com.harshit.credfix1.model.Money;
import com.harshit.credfix1.model.ServiceConfig;

import java.math.BigDecimal;

public class SubscriptionStrategy implements PricingStrategy {


    @Override
    public Money calculate(long quantity, ServiceConfig config) {
        BigDecimal total = config.getSubscriptionFee();
        if(quantity > config.getIncludedUnits()) {
            long extra = quantity - config.getIncludedUnits();
            total = total.add(config.getOverageRate().multiply(BigDecimal.valueOf(extra)));
        }
        return new Money(total);
    }
}
