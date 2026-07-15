package com.harshit.credfix1.pricing;

import com.harshit.credfix1.model.Money;
import com.harshit.credfix1.model.ServiceConfig;
import com.harshit.credfix1.model.Tier;

import java.math.BigDecimal;
import java.util.List;

public class TieredStrategy implements PricingStrategy {

    @Override
    public Money calculate(long quantity, ServiceConfig config) {
        BigDecimal total = BigDecimal.ZERO;
        long remaining = quantity;
        List<Tier> tiers = config.getTiers();
        for (Tier tier : tiers) {
            if (remaining <= 0) {
                break;
            }
            long units = Math.min(remaining, tier.getLimit());
            total = total.add(tier.getRate().multiply(BigDecimal.valueOf(units)));
            remaining -= units;
        }
        // If last tier represents unlimited usage
        if (remaining > 0) {
            Tier lastTier = tiers.getLast();
            total = total.add(lastTier.getRate().multiply(BigDecimal.valueOf(remaining)));
        }
        return new Money(total);
    }
}