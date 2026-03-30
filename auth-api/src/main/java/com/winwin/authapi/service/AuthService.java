package com.winwin.authapi.service;

import com.winwin.authapi.exception.custom.DuplicateEmailException;
import com.winwin.authapi.model.User;
import com.winwin.authapi.model.dto.RegisterRequest;
import com.winwin.authapi.repo.UserRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepo userRepo;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public void saveUser(@Valid RegisterRequest registerRequest) {
        if (userRepo.findByEmail(registerRequest.email()).isPresent()) {
            throw new DuplicateEmailException("Email already exists: " + registerRequest.email());
        }

        userRepo.save(mapToUser(registerRequest));
    }
    private User mapToUser(RegisterRequest registerRequest){
        User user = new User();
        user.setEmail(registerRequest.email());
        user.setPasswordHash(encoder.encode(registerRequest.password()));
        return user;
    }
}
