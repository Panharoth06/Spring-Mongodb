package com.panharoth.mongodb.dto;

import java.util.List;

public record FilterDto(
        List<String> filters
) {
}
