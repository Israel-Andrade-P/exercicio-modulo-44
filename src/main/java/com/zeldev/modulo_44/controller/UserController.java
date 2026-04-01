package com.zeldev.modulo_44.controller;

import com.zeldev.modulo_44.model.User;
import com.zeldev.modulo_44.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/add")
    public ResponseEntity<String> register(@RequestBody User user) {
        userService.saveUser(user);
        return ResponseEntity.status(CREATED).body("User registered");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user, HttpSession session) {
        userService.loginUser(user);

        session.setAttribute("user", user.getEmail());
        session.setMaxInactiveInterval(60);

        return ResponseEntity.status(OK).body("You're in!");
    }

    @GetMapping("/secret")
    public ResponseEntity<String> secret(HttpSession session) {
        Object user = session.getAttribute("user");
        if (user == null) return ResponseEntity.status(UNAUTHORIZED).body("You're not logged in!");

        return ResponseEntity.status(OK).body("Only logged in users can access this endpoint");
    }
}
