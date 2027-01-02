package com.localforge.ten;

import java.util.*;

public final class GenericRepository<T extends Categorized> {
    private final Map<String, T> byId = new HashMap<>();
    private final Set<String> categories = new HashSet<>();

    public void save(T item) {
        Objects.requireNonNull(item, "item must not be null");
        byId.put(item.id(), item);
        categories.add(item.category());
    }

    public Optional<T> findById(String id) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        return Optional.ofNullable(byId.get(id.trim()));
    }

    public List<T> findByCategory(String category) {
        if (category == null || category.isBlank()) throw new IllegalArgumentException("category must not be blank");
        return byId.values().stream().filter(item -> item.category().equalsIgnoreCase(category.trim()))
            .sorted(Comparator.comparing(Categorized::name, String.CASE_INSENSITIVE_ORDER).thenComparing(Categorized::id))
            .toList();
    }

    public List<T> sortedByName() {
        SortedSet<T> sorted = new TreeSet<>(Comparator.comparing(Categorized::name, String.CASE_INSENSITIVE_ORDER)
            .thenComparing(Categorized::id));
        sorted.addAll(byId.values());
        return List.copyOf(sorted);
    }

    public Set<String> categories() { return Set.copyOf(categories); }
    public int size() { return byId.size(); }
}
