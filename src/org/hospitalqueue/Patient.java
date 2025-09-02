package org.hospitalqueue;

public class Patient {
    private String name;
    private String type; // Normal or Emergency
    private int severity; // instead of disease

    public Patient(String name, String type, int severity) {
        this.name = name;
        this.type = type;
        this.severity = severity;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getSeverity() {
        return severity;
    }
}
