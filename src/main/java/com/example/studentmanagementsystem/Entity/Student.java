package com.example.studentmanagementsystem.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private String course;
    private LocalDateTime createdAt;

    @PrePersist
    public void initCreatedAt(){
        createdAt = LocalDateTime.now();
    }
}
