package com.panharoth.mongodb.controller;

import com.panharoth.mongodb.dto.FilterDto;
import com.panharoth.mongodb.dto.UserResponse;
import com.panharoth.mongodb.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    @GetMapping
    public Page<UserResponse> getAllUsers(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "50") int size
    ) {
        return userService.getAllUsers(page, size);
    }

    @GetMapping("/{id}")
    public UserResponse getUserById(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @PostMapping("/filter")
    public Page<UserResponse> filterUsers(
            @RequestBody FilterDto filterDto,
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "50") int size
            ) {
        return userService.filterUsers(filterDto, page, size);
    }
}
