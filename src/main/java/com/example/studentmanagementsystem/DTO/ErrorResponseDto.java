package com.example.studentmanagementsystem.DTO;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ErrorResponseDto {
    private String message;
    private int statusCode;
    private LocalDateTime timestamp;
}
