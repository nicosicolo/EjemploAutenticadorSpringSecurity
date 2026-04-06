package org.nsicolo.springcloud.demologin.demologin.controllers;


import jakarta.validation.Valid;
import org.nsicolo.springcloud.demologin.demologin.config.auth.TokenProvider;
import org.nsicolo.springcloud.demologin.demologin.dtos.JwtDto;
import org.nsicolo.springcloud.demologin.demologin.dtos.SignInDto;
import org.nsicolo.springcloud.demologin.demologin.dtos.SignUpDto;
import org.nsicolo.springcloud.demologin.demologin.entities.User;
import org.nsicolo.springcloud.demologin.demologin.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*", methods ={RequestMethod.GET, RequestMethod.POST})
@RequestMapping("/api/v1/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private AuthService service;
    @Autowired
    private TokenProvider tokenService;

    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@RequestBody @Valid SignUpDto data) {
        service.signUp(data);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/signin")
    public ResponseEntity<JwtDto> signIn(@RequestBody @Valid SignInDto data) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.login(), data.password());
        var authUser = authenticationManager.authenticate(usernamePassword);
        var accessToken = tokenService.generateAccessToken((User) authUser.getPrincipal());
        return ResponseEntity.ok(new JwtDto(accessToken));
    }


}
