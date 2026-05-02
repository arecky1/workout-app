package com.example.exercise.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getCurrentUser(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getWeight(),
                user.getHeight(),
                user.getAge(),
                user.getGender(),
                user.getGoal()
        );
    }
    public UserResponse updateProfile(Authentication authentication, UpdateProfileRequest request) {
        User user =  (User) authentication.getPrincipal();

        if (request.getWeight() != null) user.setWeight(request.getWeight());
        if (request.getHeight() != null) user.setHeight(request.getHeight());
        if (request.getAge() != null) user.setAge(request.getAge());
        if (request.getGender() != null) user.setGender(request.getGender());
        if (request.getGoal() != null) user.setGoal(request.getGoal());

        userRepository.save(user);
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getWeight(),
                user.getHeight(),
                user.getAge(),
                user.getGender(),
                user.getGoal()
        );
    }
}
