package com.rossarah.jwt.repository;

import com.rossarah.jwt.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String userName);
    Optional<User> findByEmailId(String emailId);
    Optional<User> findByUserNameAndPwd(String userName, String pwd);
    boolean existsByUserName(String userName);
    boolean existsByEmailId(String emailId);
}

