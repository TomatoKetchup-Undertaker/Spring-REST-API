package com.localforge.ten;

import java.util.Objects;

public abstract class Person implements Describable {
    private final String id;
    private final String name;

    protected Person(String id, String name) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("id must not be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name must not be blank");
        this.id = id.trim();
        this.name = name.trim();
    }

    public String id() { return id; }
    public String name() { return name; }
    protected abstract String role();

    @Override public String describe() { return role() + " " + name + " (" + id + ")"; }

    @Override public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Person person)) return false;
        return id.equals(person.id);
    }

    @Override public int hashCode() { return Objects.hash(id); }
}
