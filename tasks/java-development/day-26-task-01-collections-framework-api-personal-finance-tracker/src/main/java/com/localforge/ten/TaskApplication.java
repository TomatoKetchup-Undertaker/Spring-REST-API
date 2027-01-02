package com.localforge.ten;

public final class TaskApplication {
    private TaskApplication() {}

    public static void main(String[] args) {
        System.out.println("TEN Java task is ready on Java " + Runtime.version().feature());
    }
}
