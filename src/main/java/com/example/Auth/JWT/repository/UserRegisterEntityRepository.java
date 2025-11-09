package com.example.Auth.JWT.repository;

import com.example.Auth.JWT.entity.UserRegisterEntity;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRegisterEntityRepository extends MongoRepository<UserRegisterEntity, String> {
    Optional<UserRegisterEntity> findByUsername(String username);
}
