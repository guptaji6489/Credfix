package com.harshit.credfix1.pricing;

import com.harshit.credfix1.model.Money;
import com.harshit.credfix1.model.ServiceConfig;

public interface PricingStrategy {
    Money calculate(long quantity, ServiceConfig config);
}
