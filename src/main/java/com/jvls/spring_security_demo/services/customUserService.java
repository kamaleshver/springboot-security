package com.jvls.spring_security_demo.services;
import com.jvls.spring_security_demo.entity.userEntity;
import com.jvls.spring_security_demo.repository.userRespository;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@Primary
public class customUserService  implements UserDetailsService {

    final private userRespository userRespository;

    customUserService(userRespository userRespository){
        this.userRespository = userRespository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         userEntity user = userRespository.findByuserName(username).orElseThrow(()-> new UsernameNotFoundException("user not found"));

         return User.withUsername(user.getUserName())
                 .password(user.getPassword())
                 .roles(user.getRole())
                 .build();
    }
}
