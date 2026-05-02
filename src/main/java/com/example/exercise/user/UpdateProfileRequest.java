package com.example.exercise.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProfileRequest {
    private Double weight;
    private Double height;
    private Integer age;
    private Gender gender;
    private Goal goal;
}
