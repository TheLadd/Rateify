package com.rateify.model;

public enum AuditAction {
    CREATE(1, "CREATE"),
    EDIT(2, "EDIT"),
    DELETE(3, "DELETE");

    private final int id;
    private final String name;

    AuditAction(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public static AuditAction findById(int id){
        for (AuditAction action : AuditAction.values()) {
            if (action.id == id) return action;
        }
        throw  new RuntimeException(String.format("Audit action with id: %d does not exist!",id));
    }
}