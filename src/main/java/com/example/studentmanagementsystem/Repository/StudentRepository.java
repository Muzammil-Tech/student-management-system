package com.example.studentmanagementsystem.Repository;

import com.example.studentmanagementsystem.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long> {
    Optional<Student> findByEmail(String email);
    List<Student> findByCourse(String course);
    List<Student> findByAge(Integer age);
    List<Student> findByAgeGreaterThanEqual(Integer age);
    List<Student> findByAgeLessThanEqual(Integer age);
    List<Student> findByCourseContainingIgnoreCase(String course);
    List<Student> findByNameContainingIgnoreCase(String name);
}