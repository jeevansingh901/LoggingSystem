package org.logger.enums;

public enum Severity {
    LOW("low"),
    HIGH("high"),
    WARN("warn");


    private  String name;

    Severity(String name){
        this.name=name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
