package com.example.studentmanagementsystem.DTO;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class StudentResponseDto {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String course;
    private LocalDateTime createdAt;
}
