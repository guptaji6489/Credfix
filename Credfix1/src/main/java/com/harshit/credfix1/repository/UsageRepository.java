package com.harshit.credfix1.repository;

import com.harshit.credfix1.model.UsageEvent;

import java.time.LocalDateTime;
import java.util.List;

public interface UsageRepository {
    void save(UsageEvent event);
    List<UsageEvent> findUsage(String userId, LocalDateTime start, LocalDateTime end);
}
