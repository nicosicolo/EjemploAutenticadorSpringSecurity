package org.nsicolo.springcloud.demologin.demologin.dtos;

import org.nsicolo.springcloud.demologin.demologin.enums.UserRole;

public record SignUpDto(
        String login,
        String password,
        UserRole role) {
}
