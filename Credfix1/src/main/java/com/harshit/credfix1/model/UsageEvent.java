package com.harshit.credfix1.model;

import com.harshit.credfix1.enums.ServiceType;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class UsageEvent {

    private final String userId;
    private final String resourceId;
    private final ServiceType serviceType;
    private final long quantity;
    private final String unit;
    private final LocalDateTime timestamp;


    public UsageEvent(
            String userId,
            String resourceId,
            ServiceType serviceType,
            long quantity,
            String unit,
            LocalDateTime timestamp) {

        this.userId = userId;
        this.resourceId = resourceId;
        this.serviceType = serviceType;
        this.quantity = quantity;
        this.unit = unit;
        this.timestamp = timestamp;
    }
}
