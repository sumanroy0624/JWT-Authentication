package com.demo_security.Controllers;

import com.demo_security.dtos.LoginRequest;
import com.demo_security.dtos.LoginResponse;
import com.demo_security.jwt.JwtUtils;
import com.demo_security.model.UsersDetails;
import com.demo_security.repo.UserRepo;
import com.demo_security.service.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collections;
import java.util.List;

@RestController
public class TestController {

    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepo userRepo;

    @GetMapping("/hello")
    public String sayHello(){
        return "hello world";
    }

    @GetMapping("/names")
    public String names(){
        return "Suman Roy";
    }

    private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    @PostMapping("/register")
    public String register(@RequestBody UsersDetails user){
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
        return "Success";
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        Authentication authentication;
        try{
           authentication=authenticationManager.authenticate(new
                   UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword()));

            System.out.println("in validating stage");
        }catch (Exception e){
          return new ResponseEntity<>("bad credentials", HttpStatus.BAD_REQUEST);
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
        UsersDetails usersDetails = userPrincipal.getUser();

        String jwtToken=jwtUtils.generateTokenFromUsername(usersDetails);

        List<String> roles= Collections.singletonList("admin");

        LoginResponse response=new LoginResponse(jwtToken,usersDetails.getUsername(),roles);

        return ResponseEntity.ok(response);



    }
}
