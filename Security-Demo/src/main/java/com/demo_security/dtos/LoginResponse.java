package com.demo_security.dtos;

import lombok.*;

import java.util.List;
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@ToString
public class LoginResponse {
    private String jwtToken;
    private String username;
    private List<String>roles;
}
