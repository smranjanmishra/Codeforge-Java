package com.lambdafunctionalinterface.model;

public class Task {
    private String name;
    private String type;
    private int priority;

    public Task(String name, String type, int priority) {
        this.name = name;
        this.type = type;
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public String toString() {
        return "[" + type + "] " + name + " (Priority: " + priority + ")";
    }
}
