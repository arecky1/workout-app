package com.example.exercise.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserQueryService {

    private final UserRepository userRepository;

    public UserResponse getCurrentUser(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return toResponse(user);
    }
    public UserResponse updateProfile(Authentication authentication, UpdateProfileRequest request) {
        User user =  (User) authentication.getPrincipal();

        if (request.getWeight() != null) user.setWeight(request.getWeight());
        if (request.getHeight() != null) user.setHeight(request.getHeight());
        if (request.getAge() != null) user.setAge(request.getAge());
        if (request.getGender() != null) user.setGender(request.getGender());
        if (request.getGoal() != null) user.setGoal(request.getGoal());

        userRepository.save(user);
        return toResponse(user);
    }

    @Override
    public UserResponse findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Użytkownik nie znaleziony: " + id));

        return toResponse(user);
    }

    @Override
    public List<UserResponse> searchByUsername(String query) {
        return userRepository.searchByUsername(query)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getWeight(),
                user.getHeight(),
                user.getAge(),
                user.getGender(),
                user.getGoal()
        );
    }
}
