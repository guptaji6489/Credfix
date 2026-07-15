package com.harshit.credfix1.service;

import com.harshit.credfix1.enums.ServiceType;
import com.harshit.credfix1.model.InvoiceLine;
import com.harshit.credfix1.model.Money;
import com.harshit.credfix1.model.ServiceConfig;
import com.harshit.credfix1.model.UsageEvent;
import com.harshit.credfix1.pricing.PricingEngine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class InvoiceGenerator {
    private final PricingEngine pricingEngine;
    public InvoiceGenerator(PricingEngine pricingEngine) {
        this.pricingEngine = pricingEngine;
    }


    public List<InvoiceLine> generateLines(List<UsageEvent> events, Map<ServiceType, ServiceConfig> configs) {
        List<InvoiceLine> lines = new ArrayList<>();
        for(UsageEvent event : events) {
            ServiceConfig config = configs.get(event.getServiceType());
            if(config == null) {
                throw new IllegalArgumentException("Missing config for service " + event.getServiceType());
            }
            Money charge = pricingEngine.calculate(event.getQuantity(), config);
            InvoiceLine line = new InvoiceLine(event.getResourceId(), event.getServiceType(), event.getQuantity(), charge);
            lines.add(line);
        }
        return lines;
    }
}