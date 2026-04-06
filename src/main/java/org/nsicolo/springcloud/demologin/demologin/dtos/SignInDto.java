package org.nsicolo.springcloud.demologin.demologin.dtos;

public record SignInDto(
        String login,
        String password
) {
}
