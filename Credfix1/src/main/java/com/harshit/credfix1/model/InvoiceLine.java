package com.harshit.credfix1.model;
import com.harshit.credfix1.enums.ServiceType;
import lombok.Getter;

@Getter
public class InvoiceLine {
    private final String resourceId;
    private final ServiceType serviceType;
    private final long quantity;
    private final Money amount;

    public InvoiceLine(
            String resourceId,
            ServiceType serviceType,
            long quantity,
            Money amount) {

        this.resourceId = resourceId;
        this.serviceType = serviceType;
        this.quantity = quantity;
        this.amount = amount;
    }
}