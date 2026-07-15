package com.harshit.credfix1;

import com.harshit.credfix1.config.PricingConfigLoader;
import com.harshit.credfix1.enums.BillingType;
import com.harshit.credfix1.enums.ServiceType;
import com.harshit.credfix1.model.Invoice;
import com.harshit.credfix1.model.ServiceConfig;
import com.harshit.credfix1.model.UsageEvent;
import com.harshit.credfix1.pricing.*;
import com.harshit.credfix1.repository.InMemoryUsageRepository;
import com.harshit.credfix1.repository.UsageRepository;
import com.harshit.credfix1.service.BillingService;
import com.harshit.credfix1.service.InvoiceGenerator;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Credfix1Application {

    static void main() throws IOException {
        PricingConfigLoader loader = new PricingConfigLoader();
        Map<ServiceType, ServiceConfig> configs = loader.load("src/main/java/com/harshit/credfix1/config/pricing.properties");
        Map<BillingType, PricingStrategy> strategies = new EnumMap<>(BillingType.class);
        strategies.put(BillingType.FLAT, new FlatRateStrategy());
        strategies.put(BillingType.TIERED, new TieredStrategy());
        strategies.put(BillingType.SUBSCRIPTION, new SubscriptionStrategy());
        PricingEngine pricingEngine = new PricingEngine(strategies);
        UsageRepository repository = new InMemoryUsageRepository();

        repository.save(new UsageEvent("user2", "vm-2", ServiceType.COMPUTE, 50, "hours",
                        LocalDateTime.of(2026,1,15,10,0)));
        repository.save(new UsageEvent("user1", "api-prod", ServiceType.API, 1_250_000, "calls",
                        LocalDateTime.of(2026,1,20,10,0)));
        repository.save(new UsageEvent("user1", "bucket-prod", ServiceType.STORAGE, 500, "GB-hour",
                        LocalDateTime.of(2026,1,5,10,0)));
        repository.save(new UsageEvent("user1", "vm-prod", ServiceType.COMPUTE, 1200, "hours",
                        LocalDateTime.of(2026,1,10,10,0)));

        InvoiceGenerator generator = new InvoiceGenerator(pricingEngine);
        BillingService billingService = new BillingService(repository, generator);

        Invoice invoice = billingService.generateInvoice("user1", LocalDateTime.of(2026,1,1,0,0),
                        LocalDateTime.of(2026,2,1,0,0), configs);
        System.out.println(invoice);
    }

}
