package org.nsicolo.springcloud.demologin.demologin.services;

import com.auth0.jwt.exceptions.JWTVerificationException;
import org.nsicolo.springcloud.demologin.demologin.dtos.SignUpDto;
import org.nsicolo.springcloud.demologin.demologin.entities.User;
import org.nsicolo.springcloud.demologin.demologin.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {
    @Autowired
    UserRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        var user = repository.findByLogin(username);
        return user;
    }

    public UserDetails signUp (SignUpDto data) throws JWTVerificationException {
        if(repository.findByLogin(data.login()) != null) {
            throw new JWTVerificationException("Username already exists");
        } //Check if the username is already registered.
        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());
        User newUser = new User(data.login(), encryptedPassword, data.role());
        return repository.save(newUser);
    }
}
