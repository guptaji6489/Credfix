package com.harshit.credfix1.config;

import com.harshit.credfix1.enums.BillingType;
import com.harshit.credfix1.enums.ServiceType;
import com.harshit.credfix1.model.ServiceConfig;
import com.harshit.credfix1.model.Tier;

import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class PricingConfigLoader {
    public Map<ServiceType, ServiceConfig> load(String filePath) throws IOException {
        Properties properties = new Properties();
        try(FileInputStream input = new FileInputStream(filePath)) {
            properties.load(input);
        }
        Map<ServiceType, ServiceConfig> configs = new HashMap<>();
        configs.put(ServiceType.STORAGE, loadStorage(properties));
        configs.put(ServiceType.COMPUTE, loadCompute(properties));
        configs.put(ServiceType.API, loadApi(properties));
        return configs;
    }

    private ServiceConfig loadStorage(Properties props) {
        ServiceConfig config = new ServiceConfig(ServiceType.STORAGE, BillingType.valueOf(props.getProperty("storage.billingType").toUpperCase()));
        config.setRate(new BigDecimal(props.getProperty("storage.rate")));
        return config;
    }

    private ServiceConfig loadCompute(Properties props) {
        ServiceConfig config = new ServiceConfig(ServiceType.COMPUTE, BillingType.valueOf(props.getProperty("compute.billingType").toUpperCase()));
        List<Tier> tiers = new ArrayList<>();
        int tier = 1;
        while(true) {
            String limit = props.getProperty("compute.tier" + tier + ".limit");
            String rate = props.getProperty("compute.tier" + tier + ".rate");
            if(limit == null) {
                break;
            }
            tiers.add(new Tier(Long.parseLong(limit), new BigDecimal(rate)));
            tier++;
        }
        config.setTiers(tiers);
        return config;
    }

    private ServiceConfig loadApi(Properties props) {
        ServiceConfig config = new ServiceConfig(ServiceType.API, BillingType.valueOf(props.getProperty("api.billingType").toUpperCase()));
        config.setSubscriptionFee(new BigDecimal(props.getProperty("api.subscriptionFee")));
        config.setIncludedUnits(Long.parseLong(props.getProperty("api.includedUnits")));
        config.setOverageRate(new BigDecimal(props.getProperty("api.overageRate")));
        return config;
    }
}