package com.jvls.spring_security_demo.controller;

import com.jvls.spring_security_demo.Dto.authLoginDto;
import com.jvls.spring_security_demo.security.jwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("auth")
public class authController {

    private final AuthenticationManager authenticationManager;
    private final jwtUtils jwtUtils;
    public authController(AuthenticationManager authenticationManager, jwtUtils jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.jwtUtils = jwtUtils;

    }

    // we may use the userEntity for request body, but it is not good way because we have role by default it is null. not good practice.
    @PostMapping("/login")
    public ResponseEntity<Map.Entry<String, String>> login(@RequestBody authLoginDto authDetails){
        try {
            Authentication token = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authDetails.username(),
                            authDetails.password()
                    )
            );
            UserDetails user = (UserDetails) token.getPrincipal();
            String jwtToken = jwtUtils.generateToken(user);
            return ResponseEntity.ok(Map.entry("token",jwtToken));
        } catch (Exception e) {
            return ResponseEntity.ok(Map.entry("Error","Invalid User"));

        }

    }
}
