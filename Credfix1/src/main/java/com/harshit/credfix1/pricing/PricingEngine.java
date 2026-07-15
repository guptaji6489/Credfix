package com.harshit.credfix1.pricing;

import com.harshit.credfix1.enums.BillingType;
import com.harshit.credfix1.model.Money;
import com.harshit.credfix1.model.ServiceConfig;

import java.util.Map;

public class PricingEngine {
    private final Map<BillingType, PricingStrategy> strategies;
    public PricingEngine(Map<BillingType, PricingStrategy> strategies) {
        this.strategies = strategies;
    }

    public Money calculate(long quantity, ServiceConfig config) {
        PricingStrategy strategy = strategies.get(config.getBillingType());
        if(strategy == null) {
            throw new IllegalArgumentException("Unsupported billing type: " + config.getBillingType());
        }
        return strategy.calculate(quantity, config);
    }
}