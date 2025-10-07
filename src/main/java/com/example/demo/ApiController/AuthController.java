package com.example.demo.ApiController;

import com.example.demo.dao.UserService;
import com.example.demo.entity.User;
import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api")
public class AuthController {
    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String processRegister(@RequestBody User user) {
        boolean success = userService.registerUser(user.getEmail(), user.getPassword());
        if (!success){
            return "Email already exists";
        }
        return "User registered successfully!";
    }
    //Login
    @PostMapping("/login")
    public String processLogin(@RequestBody User user) {
        boolean authenticated = userService.authenticate(user.getEmail(), user.getPassword());
        if (authenticated) {
            return "Logged in successfully!";
        }
        return "Invalid email or password!";
    }

    @GetMapping("/users")
    public java.util.List<User> getAllUsers() {
        return userService.getAllUsers();
    }
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable int id) {
        Optional<User> user = userService.getUserById(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }


}
