package com.example.SpringSecurityDemo.controller;

import com.example.SpringSecurityDemo.security.JwtUtils;
import com.example.SpringSecurityDemo.security.loginRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JwtUtils jwtUtils;

//    @PreAuthorize("hasRole('admin')")
//    for making the below method authorized aka (method based access control)
    @GetMapping("/demo")
    public String demo(){
        return "Hello world";
    }

    @GetMapping("/admin")
    public String admin(){
        return "HELLO ADMIN";
    }

    @GetMapping("/user")
    public String user(){
        return "HELLO USER";
    }

    @PostMapping("/signin")
    public String login(@RequestBody loginRequest loginRequest){
        Authentication authentication;
        try{
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );
        }catch (ArithmeticException e){
            e.printStackTrace();
            return "Could not Authenticate";
        }
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwtToken = jwtUtils.generateTokenFromUsername(userDetails);

        return jwtToken;
    }
}
