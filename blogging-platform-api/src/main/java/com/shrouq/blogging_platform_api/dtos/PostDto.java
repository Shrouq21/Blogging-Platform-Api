package com.shrouq.blogging_platform_api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PostDto(@NotBlank  String title,@NotBlank String content, @NotBlank String category,@NotNull List<String> tags) {

}
