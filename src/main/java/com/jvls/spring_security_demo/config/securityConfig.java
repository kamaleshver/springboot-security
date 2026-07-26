package com.jvls.spring_security_demo.config;

import com.jvls.spring_security_demo.security.jwtFilter;
import com.jvls.spring_security_demo.services.customUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class securityConfig {

    //we need to register and register as single bean
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, jwtFilter jwtFilter){
        http
                .sessionManagement((sess)-> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth ->
                    auth.requestMatchers(HttpMethod.POST,"/api/user").permitAll()
                        .requestMatchers("/api/user/**").authenticated()
                        .requestMatchers("/home").permitAll()
                        .anyRequest().permitAll()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailService(){
        UserDetails admin = User.withUsername("alice")
                .password(passwordEncoder().encode("admin@123"))
                .roles("admin")
                .build();
        UserDetails user = User.withUsername("zack")
                .password(passwordEncoder().encode("admin@123"))
                .roles("user")
                .build();

        return new InMemoryUserDetailsManager(admin,user);
    }

    @Bean
    public AuthenticationProvider authenticationProvider(@Qualifier("customUserService") UserDetailsService userService){
        DaoAuthenticationProvider authenticator = new DaoAuthenticationProvider(userService);
        authenticator.setPasswordEncoder(passwordEncoder());
        return authenticator;
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config){
        return config.getAuthenticationManager();
    }
}
