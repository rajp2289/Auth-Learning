package com.example.Auth.OAuth.Controller;

import com.example.Auth.JWT.service.UserRegisterEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.DefaultOidcUser;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserDetailsController {
    @Autowired
    UserRegisterEntityService userRegisterEntityService;


    @GetMapping("/")
    public String defaultHomePageMethod(){
        return "hello, you are logged in";
    }
    @GetMapping("/getusers")
    public ResponseEntity<?> getUsersDetails(){


            return  ResponseEntity.ok(userRegisterEntityService.getUsers());



    }
}

