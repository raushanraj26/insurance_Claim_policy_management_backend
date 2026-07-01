package com.monocept.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserStatusUpdateRequestDto {

    private boolean active;

    @NotBlank(message = "Remarks are required")
    private String remarks;
}
