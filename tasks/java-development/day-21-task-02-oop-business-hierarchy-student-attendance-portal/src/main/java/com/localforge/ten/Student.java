package com.localforge.ten;

public final class Student extends Person {
    private final String program;

    public Student(String id, String name, String program) {
        super(id, name);
        if (program == null || program.isBlank()) throw new IllegalArgumentException("program must not be blank");
        this.program = program.trim();
    }

    public String program() { return program; }
    @Override protected String role() { return "Student"; }
    @Override public String describe() { return super.describe() + "; program=" + program; }
}
