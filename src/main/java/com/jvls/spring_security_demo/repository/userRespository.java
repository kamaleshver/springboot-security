package com.jvls.spring_security_demo.repository;

import com.jvls.spring_security_demo.entity.userEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface userRespository extends JpaRepository<userEntity,Long> {
    Optional<userEntity> findByuserName(String userName);
}
