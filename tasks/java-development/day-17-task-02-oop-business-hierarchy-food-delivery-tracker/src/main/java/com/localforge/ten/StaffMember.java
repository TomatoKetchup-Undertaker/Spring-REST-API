package com.localforge.ten;

public final class StaffMember extends Person {
    private final String department;

    public StaffMember(String id, String name, String department) {
        super(id, name);
        if (department == null || department.isBlank()) throw new IllegalArgumentException("department must not be blank");
        this.department = department.trim();
    }

    public String department() { return department; }
    @Override protected String role() { return "Staff"; }
    @Override public String describe() { return super.describe() + "; department=" + department; }
}
