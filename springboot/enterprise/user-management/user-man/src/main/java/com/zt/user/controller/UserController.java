package com.zt.user.controller;

import com.zt.user.config.SecurityConfig;
import com.zt.user.entity.User;
import com.zt.user.repository.UserRepository;
import com.zt.user.repository.constant.REPOSITORY_RESPONSE;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    SecurityConfig securityConfig;

    @GetMapping("/")
    public String indx() {
        return "error 404";
    }

    @GetMapping("/index")
    public String index() {
        return "error 404";
    }

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(REPOSITORY_RESPONSE.USER_REPO.REGISTER_ERROR_USERNAME_TAKEN.getMessage());
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(REPOSITORY_RESPONSE.USER_REPO.REGISTER_ERROR_EMAIL_TAKEN.getMessage());
        }

        user.setPassword(securityConfig.passwordEncoder().encode(user.getPassword()));
        userRepository.save(user);

        return ResponseEntity.ok().body(REPOSITORY_RESPONSE.USER_REPO.REGISTER_OK.getMessage());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            return ResponseEntity.badRequest().body(REPOSITORY_RESPONSE.USER_REPO.DELETE_ERROR_USER_NOT_FOUND.getMessage());
        }
        userRepository.deleteById(id);
        return ResponseEntity.ok().body(REPOSITORY_RESPONSE.USER_REPO.DELETE_OK.getMessage());
    }

    @GetMapping("/username")
    public ResponseEntity<User> getUserByUsername(@RequestParam(name = "username") String username) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (!userOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userOptional.get());
    }

    @GetMapping("/id")
    public ResponseEntity<User> getUserById(@RequestParam(name = "id") Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (!userOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userOptional.get());
    }

    @GetMapping("/count")
    public ResponseEntity<Long> getUserCount() {
        long count = userRepository.count();
        return ResponseEntity.ok(count);
    }

}
