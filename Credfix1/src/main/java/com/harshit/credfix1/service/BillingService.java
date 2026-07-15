package com.harshit.credfix1.service;

import com.harshit.credfix1.enums.ServiceType;
import com.harshit.credfix1.model.Invoice;
import com.harshit.credfix1.model.InvoiceLine;
import com.harshit.credfix1.model.ServiceConfig;
import com.harshit.credfix1.model.UsageEvent;
import com.harshit.credfix1.repository.UsageRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class BillingService {
    private final UsageRepository repository;
    private final InvoiceGenerator invoiceGenerator;

    public BillingService(UsageRepository repository, InvoiceGenerator invoiceGenerator) {
        this.repository = repository;
        this.invoiceGenerator = invoiceGenerator;
    }

    public Invoice generateInvoice(String userId, LocalDateTime start, LocalDateTime end,
            Map<ServiceType, ServiceConfig> configs) {
        List<UsageEvent> events = repository.findUsage(userId, start, end);
        List<InvoiceLine> lines = invoiceGenerator.generateLines(events, configs);
        return new Invoice(userId, start.toLocalDate(), end.toLocalDate(), lines);
    }
}