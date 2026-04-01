package com.zeldev.modulo_44.service;

import com.zeldev.modulo_44.model.User;
import com.zeldev.modulo_44.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserService {
    private final UserRepository userRepository;

    public void saveUser(User user) {
        userRepository.save(user);
    }

    public void loginUser(User user) {
        var userDB = userRepository.findByEmail(user.getEmail()).orElseThrow(() -> new IllegalArgumentException("User not found"));
        matchPasswords(userDB, user.getPassword());
    }

    private void matchPasswords(User userDB, String password){
        if (!userDB.getPassword().equals(password)) throw new RuntimeException("Email and/or Password incorrect");
    }
}
