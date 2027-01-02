package com.localforge.ten;

public final class TaskApplication {
    private TaskApplication() {}

    public static String environmentSummary() {
        int feature = Runtime.version().feature();
        if (feature < 17) throw new IllegalStateException("Java 17 or newer is required.");
        return "TEN Java toolchain ready; Java " + feature;
    }

    public static void main(String[] args) {
        System.out.println(environmentSummary());
    }
}
