package org.nsicolo.springcloud.demologin.demologin.enums;

import org.apache.catalina.User;

public enum UserRole {
    ADMIN("admin"),
    USER("user");

    private String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getValue() {
        return role;
    }
}
