package com.arjun.dbbackup.service;

import com.arjun.dbbackup.model.User;
import com.arjun.dbbackup.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository repository;

    public AuthService(UserRepository repository) {
        this.repository = repository;
    }

    public String register(User user){

        Optional<User> existingUser = repository.findByEmail(user.getEmail());

        if(existingUser.isPresent()){
            return "Email already registered";
        }

        repository.save(user);

        return "Registration successful";
    }

    public String login(User user){

        Optional<User> dbUser = repository.findByEmail(user.getEmail());

        if(dbUser.isEmpty()){
            return "User not found";
        }

        if(dbUser.get().getPassword().equals(user.getPassword())){
            return user.getEmail();   // ✅ IMPORTANT FIX
        }

        return "Wrong password";
    }
}
