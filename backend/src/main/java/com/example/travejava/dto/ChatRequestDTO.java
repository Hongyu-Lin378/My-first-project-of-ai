package com.example.travejava.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChatRequestDTO {
    @NotBlank(message = "Message cannot be blank")
    private String message;
}
