package com.shrouq.blogging_platform_api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.List;

public record ResponsePostDto(Long id,String title, String content, String category, List<String> tags,
                              LocalDateTime createdTime, LocalDateTime updatedTime) {
}
