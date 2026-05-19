package com.panharoth.mongodb.service;

import com.panharoth.mongodb.dto.FilterDto;
import com.panharoth.mongodb.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    Page<UserResponse> filterUsers(FilterDto filterDto, int page, int size);
    Page<UserResponse> getAllUsers(int page, int size);
    UserResponse getUserById(String id);
}
