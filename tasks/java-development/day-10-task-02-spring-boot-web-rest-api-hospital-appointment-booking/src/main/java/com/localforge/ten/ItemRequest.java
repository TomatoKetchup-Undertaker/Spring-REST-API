package com.localforge.ten;

import jakarta.validation.constraints.NotBlank;

public record ItemRequest(@NotBlank String name, @NotBlank String category) {}
