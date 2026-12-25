package com.localforge.ten;

public final class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(long id) { super("Item " + id + " was not found."); }
}
