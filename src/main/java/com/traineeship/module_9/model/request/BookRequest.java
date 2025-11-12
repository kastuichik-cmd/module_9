package com.traineeship.module_9.model.request;

import jakarta.validation.constraints.NotBlank;

public record BookRequest(
        @NotBlank String title
) {}
