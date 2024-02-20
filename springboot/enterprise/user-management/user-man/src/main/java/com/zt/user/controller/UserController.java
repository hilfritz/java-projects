package com.zt.user.controller;

import com.zt.user.config.SecurityConfig;
import com.zt.user.entity.User;
import com.zt.user.repository.constant.REPOSITORY_RESPONSE;
import com.zt.user.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User Management", description = "Operations related to user management")
public class UserController {

    @Autowired
    private UserService userService;
    //@Autowired
    //private UserRepository userRepository;

    @Autowired
    private SecurityConfig securityConfig;

    @GetMapping("/")
    @Operation(summary = "Default endpoint", description = "Returns an error message.")
    public String indx() {
        return "error 404";
    }

    @GetMapping("/index")
    @Operation(summary = "Another endpoint", description = "Returns an error message.")
    public String index() {
        return "error 404";
    }

    @GetMapping("/all")
    @Operation(summary = "Get all users", description = "Retrieve a list of all users.")
    public List<User> getAllUsers() {
        return userService.findAll();
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user", description = "Registers a new user.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User registered successfully"),
            @ApiResponse(responseCode = "400", description = "Username or email already taken")
    })
    public ResponseEntity<String> registerUser(@RequestBody User user) {
        if (userService.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body(REPOSITORY_RESPONSE.USER_REPO.REGISTER_ERROR_USERNAME_TAKEN.getMessage());
        }

        if (userService.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(REPOSITORY_RESPONSE.USER_REPO.REGISTER_ERROR_EMAIL_TAKEN.getMessage());
        }

        user.setPassword(securityConfig.passwordEncoder().encode(user.getPassword()));
        userService.save(user);

        return ResponseEntity.ok().body(REPOSITORY_RESPONSE.USER_REPO.REGISTER_OK.getMessage());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a user", description = "Deletes a user by ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User deleted successfully"),
            @ApiResponse(responseCode = "400", description = "User not found")
    })
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        Optional<User> userOptional = userService.findById(id);
        if (!userOptional.isPresent()) {
            return ResponseEntity.badRequest().body(REPOSITORY_RESPONSE.USER_REPO.DELETE_ERROR_USER_NOT_FOUND.getMessage());
        }
        userService.deleteById(id);
        return ResponseEntity.ok().body(REPOSITORY_RESPONSE.USER_REPO.DELETE_OK.getMessage());
    }

    @GetMapping("/username")
    @Operation(summary = "Get user by username", description = "Retrieves a user by username.")
    @ApiResponse(responseCode = "200", description = "User retrieved successfully")
    @ApiResponse(responseCode = "404", description = "User not found")


    public ResponseEntity<User> getUserByUsername(@RequestParam(name = "username") String username) {
        Optional<User> userOptional = userService.findByUsername(username);
        if (!userOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userOptional.get());
    }

    @GetMapping("/id")
    @Operation(summary = "Get user by ID", description = "Retrieves a user by ID.")
    @ApiResponse(responseCode = "200", description = "User retrieved successfully")
    @ApiResponse(responseCode = "404", description = "User not found")
    public ResponseEntity<User> getUserById(@RequestParam(name = "id") Long id) {
        Optional<User> userOptional = userService.findById(id);
        if (!userOptional.isPresent()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userOptional.get());
    }

    @GetMapping("/count")
    @Operation(summary = "Get user count", description = "Retrieves the count of all users.")
    public ResponseEntity<Long> getUserCount() {
        long count = userService.count();
        return ResponseEntity.ok(count);
    }
}
