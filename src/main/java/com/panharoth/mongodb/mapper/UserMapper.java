package com.panharoth.mongodb.mapper;

import com.panharoth.mongodb.dto.UserResponse;
import com.panharoth.mongodb.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(User user);
}
