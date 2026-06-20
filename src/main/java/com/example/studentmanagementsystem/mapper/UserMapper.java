package com.example.studentmanagementsystem.mapper;

import com.example.studentmanagementsystem.DTO.StudentRequestDto;
import com.example.studentmanagementsystem.DTO.StudentResponseDto;
import com.example.studentmanagementsystem.Entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    Student toEntity(StudentRequestDto studentRequestDto);
    StudentResponseDto toEntityDto(Student student);
    void updateStudentFromDto(StudentRequestDto studentDto,@MappingTarget Student student);
    List<StudentResponseDto> toEntityDtoList(List<Student> studentList);
}
