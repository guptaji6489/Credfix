package com.harshit.credfix1.model;

import lombok.Getter;

import java.time.LocalDate;
import java.util.List;

@Getter
public class Invoice {
    private final String userId;
    private final LocalDate start;
    private final LocalDate end;
    private final List<InvoiceLine> lines;

    public Invoice(String userId, LocalDate start, LocalDate end, List<InvoiceLine> lines) {
        this.userId = userId;
        this.start = start;
        this.end = end;
        this.lines = lines;
    }

    public Money getTotal() {
        Money total = new Money(java.math.BigDecimal.ZERO);
        for(InvoiceLine line : lines) {
            total = total.add(line.getAmount());
        }
        return total;
    }

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("              USER INVOICE\n");
        sb.append("User ID : ").append(userId).append("\n");
        sb.append("Period  : ").append(start).append(" to ").append(end).append("\n\n");

        sb.append(String.format("%-12s %-15s %-10s %-10s%n",
                "Service", "Resource", "Usage", "Charge"));
        sb.append("------------------------------------------------------------\n");
        Money total = new Money(java.math.BigDecimal.ZERO);
        for (InvoiceLine line : lines) {
            sb.append(String.format("%-12s %-15s %-10d %-10s%n",
                    line.getServiceType(),
                    line.getResourceId(),
                    line.getQuantity(),
                    line.getAmount()));

            total = total.add(line.getAmount());
        }

        sb.append("------------------------------------------------------------\n");
        sb.append(String.format("%-39s %-10s%n", "TOTAL", total));

        return sb.toString();
    }
}