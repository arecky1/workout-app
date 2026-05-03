package com.example.exercise.user;

import java.util.List;

public interface UserQueryService {
    UserResponse findById(Long id);
    List<UserResponse> searchByUsername(String query);
}
