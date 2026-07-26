package com.jvls.spring_security_demo.controller;

import com.jvls.spring_security_demo.entity.userEntity;
import com.jvls.spring_security_demo.repository.userRespository;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class userController {

    final private userRespository userRespository;
    final private PasswordEncoder passwordEncoder;

    userController(userRespository userRespository, PasswordEncoder passwordEncoder){
        this.userRespository = userRespository;
        this.passwordEncoder = passwordEncoder;
    }

    @Value("${spring.application.name}")
    private String value;

    @GetMapping
    public List<userEntity> getUser(){
        return userRespository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<userEntity> getUserById(@PathVariable Long id){
        userEntity User = userRespository.findById(id).orElseThrow(()-> new RuntimeException("user Not Found"));
        return ResponseEntity.ok(User);
    }

    @PostMapping
    public ResponseEntity<@NonNull userEntity> addUser(@Valid @RequestBody userEntity user){
//        userEntity useDetails = new userEntity();
//        useDetails.setUserName(user.getUserName());
//        useDetails.setPassword(passwordEncoder.encode(user.getPassword()));
//        useDetails.setRole(user.getRole());
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userEntity userData = userRespository.save(user);
        return ResponseEntity.ok(userData);
    }

    @PutMapping("/{id}")
    public ResponseEntity<@NonNull userEntity> updateUser(@PathVariable Long id, @Valid @RequestBody userEntity user){
        userEntity userDetails = userRespository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        userDetails.setUserName(user.getUserName());
        userDetails.setPassword(passwordEncoder.encode(user.getPassword()));
        userDetails.setRole(user.getRole());
        userRespository.save(userDetails);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public <T> ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userEntity userData = userRespository.findById(id).orElseThrow(()-> new RuntimeException("User not found"));
        userRespository.delete(userData);
        return ResponseEntity.ok().build();
    }
}
