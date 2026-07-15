package com.harshit.credfix1.repository;

import com.harshit.credfix1.model.UsageEvent;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class InMemoryUsageRepository implements UsageRepository {

    private final Map<String, List<UsageEvent>> eventsByUser = new HashMap<>();

    @Override
    public void save(UsageEvent event) {
        eventsByUser.computeIfAbsent(event.getUserId(), k -> new ArrayList<>()).add(event);
    }

    @Override
    public List<UsageEvent> findUsage(String userId, LocalDateTime start, LocalDateTime end) {
        List<UsageEvent> userEvents = eventsByUser.getOrDefault(userId, Collections.emptyList());
        return userEvents.stream().filter(event -> !event.getTimestamp().isBefore(start))
                .filter(event -> event.getTimestamp().isBefore(end))
                .collect(Collectors.toList());
    }
}