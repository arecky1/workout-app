package com.example.exercise.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private Double weight;
    private Double height;
    private Integer age;
    private Gender gender;
    private Goal goal;
}
