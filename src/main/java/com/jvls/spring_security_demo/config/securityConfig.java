package com.jvls.spring_security_demo.config;

import com.jvls.spring_security_demo.services.customUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetails;

@Configuration
@EnableWebSecurity
public class securityConfig {

    @Autowired
    final private customUserService service;

    public securityConfig(customUserService service) {
        this.service = service;
    }

    //we need to register and register as single bean
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                    auth.requestMatchers(HttpMethod.POST,"/api/user").permitAll()
                        .requestMatchers("/api/user/**").authenticated()
                        .requestMatchers("/home").permitAll()
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form.permitAll().defaultSuccessUrl("/home"));

        return http.build();
    }

//    @Bean
//    public UserDetailsService userDetailService(){
//        UserDetails admin = User.withUsername("alice")
//                .password(passwordEncoder().encode("admin@123"))
//                .roles("admin")
//                .build();
//        UserDetails user = User.withUsername("zack")
//                .password(passwordEncoder().encode("admin@123"))
//                .roles("user")
//                .build();
//
//        return new InMemoryUserDetailsManager(admin,user);
//    }

    @Bean
    public UserDetailsService userDetailsService(){
        return service;
    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authenticator = new DaoAuthenticationProvider(userDetailsService());
        authenticator.setPasswordEncoder(passwordEncoder());
        return authenticator;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
