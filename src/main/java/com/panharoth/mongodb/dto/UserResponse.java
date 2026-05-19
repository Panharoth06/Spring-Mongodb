package com.panharoth.mongodb.dto;

import lombok.Builder;

@Builder
public record UserResponse (
        String id,
        String username,
        String email,
        String age
) { }
