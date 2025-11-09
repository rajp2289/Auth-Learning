package com.example.Auth.JWT.service;

import com.example.Auth.JWT.entity.UserRegisterEntity;
import com.example.Auth.JWT.repository.UserRegisterEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRegisterEntityService implements UserDetailsService {
    @Autowired
    private UserRegisterEntityRepository userAuthEntityRepository;



    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userAuthEntityRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("user not found"));
    }
    public UserDetails save(UserRegisterEntity userRegisterEntity) {
        return userAuthEntityRepository.save(userRegisterEntity);
    }

    public List<UserRegisterEntity> getUsers() {
        return userAuthEntityRepository.findAll();
    }

}
