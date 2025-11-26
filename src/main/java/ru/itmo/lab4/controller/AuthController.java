package ru.itmo.lab4.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import ru.itmo.lab4.model.User;
import ru.itmo.lab4.repository.UserRepository;

import java.util.Base64;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin // Разрешаем запросы с Vue (localhost:5173 или 8080)
public class AuthController {

    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder encoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("User exists");
        }
        user.setPassword(encoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        // Простая проверка (в реальном REST используют JWT)
        User found = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (encoder.matches(user.getPassword(), found.getPassword())) {
            // Возвращаем Basic Auth токен для простоты
            String token = Base64.getEncoder().encodeToString(
                    (found.getUsername() + ":" + user.getPassword()).getBytes());
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(401).body("Invalid credentials");
    }
}