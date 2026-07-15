package com.harshit.credfix1.model;

import com.harshit.credfix1.enums.BillingType;
import com.harshit.credfix1.enums.ServiceType;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
public class ServiceConfig {
    private final ServiceType serviceType;
    private final BillingType billingType;
    // flat pricing
    @Setter
    private BigDecimal rate;
    // tiered pricing
    @Setter
    private List<Tier> tiers;
    // subscription pricing
    @Setter
    private BigDecimal subscriptionFee;
    @Setter
    private long includedUnits;
    @Setter
    private BigDecimal overageRate;

    public ServiceConfig(ServiceType serviceType, BillingType billingType) {
        this.serviceType = serviceType;
        this.billingType = billingType;
    }
}