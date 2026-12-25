package com.localforge.ten;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class CatalogService {
    private final Map<Long, ItemResponse> items = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public List<ItemResponse> list(String query) {
        String normalized = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        return items.values().stream().filter(item -> normalized.isEmpty()
                || item.name().toLowerCase(Locale.ROOT).contains(normalized)
                || item.category().toLowerCase(Locale.ROOT).contains(normalized))
            .sorted(Comparator.comparingLong(ItemResponse::id)).toList();
    }

    public ItemResponse get(long id) {
        if (id < 1) throw new IllegalArgumentException("id must be positive");
        ItemResponse item = items.get(id);
        if (item == null) throw new ItemNotFoundException(id);
        return item;
    }

    public ItemResponse create(ItemRequest request) {
        if (request == null || request.name() == null || request.name().isBlank()
                || request.category() == null || request.category().isBlank())
            throw new IllegalArgumentException("name and category are required");
        long id = nextId.getAndIncrement();
        ItemResponse item = new ItemResponse(id, request.name().trim(), request.category().trim());
        items.put(id, item);
        return item;
    }
}
