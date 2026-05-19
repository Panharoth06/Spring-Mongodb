package com.panharoth.mongodb.service.impl;

import com.panharoth.mongodb.dto.FilterDto;
import com.panharoth.mongodb.dto.UserResponse;
import com.panharoth.mongodb.filter.FilteringFactory;
import com.panharoth.mongodb.mapper.UserMapper;
import com.panharoth.mongodb.model.User;
import com.panharoth.mongodb.repository.UserRepository;
import com.panharoth.mongodb.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> filterUsers(FilterDto filterDto, int page, int size) {

        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> filteredUsers = userRepository.
                findAllWithFilter(
                        User.class,
                        FilteringFactory.parseFromParams(filterDto.filters(), User.class),
                        pageable
                );
        return filteredUsers.map(userMapper::toUserResponse);
    }

    @Override
    public Page<UserResponse> getAllUsers(int page, int size) {

        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> users = userRepository.findAll(pageable);
        return users.map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse getUserById(String id) {
        return userRepository.findUserById(id).map(userMapper::toUserResponse).orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
                )
        );
    }
}
