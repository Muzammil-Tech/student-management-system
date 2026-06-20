package com.example.studentmanagementsystem.DTO;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRequestDto {

    @NotBlank(message = "name must not be blank")
    private String name;

    @Email(message = "invalid email format")
    @NotBlank(message = "email must not be blank")
    private String email;

    @NotNull
    @Min(value = 18,message = "age must between 18 and 60")
    @Max(value = 60,message = "age must between 18 and 60")
    private Integer age;

    @NotBlank
    private String course;
}
