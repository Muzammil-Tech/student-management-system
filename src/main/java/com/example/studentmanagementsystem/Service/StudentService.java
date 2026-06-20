package com.example.studentmanagementsystem.Service;

import com.example.studentmanagementsystem.DTO.StudentRequestDto;
import com.example.studentmanagementsystem.DTO.StudentResponseDto;
import com.example.studentmanagementsystem.Entity.Student;
import com.example.studentmanagementsystem.Repository.StudentRepository;
import com.example.studentmanagementsystem.exception.StudentNotFoundException;
import com.example.studentmanagementsystem.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final UserMapper userMapper;

    public StudentResponseDto createStudent(StudentRequestDto studentDto) {
        Student student = userMapper.toEntity(studentDto);
        return userMapper.toEntityDto(studentRepository.save(student));
    }

    public StudentResponseDto getStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found"));
        return userMapper.toEntityDto(student);
    }

    public StudentResponseDto updateStudent(Long id, StudentRequestDto studentDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("Student not found"));
        userMapper.updateStudentFromDto(studentDto,student);
        return userMapper.toEntityDto(studentRepository.save(student));
    }

    public List<StudentResponseDto> getAllStudents() {
        return userMapper.toEntityDtoList(studentRepository.findAll());
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(()-> new StudentNotFoundException("Student not found"));
        studentRepository.delete(student);
    }

    public StudentResponseDto findByEmail(String email){
        Student student = studentRepository.findByEmail(email).orElseThrow(()->new StudentNotFoundException("Student not found"));
        return userMapper.toEntityDto(student);
    }

    public List<StudentResponseDto> findByCourse(String course){
        List<Student> studentList = studentRepository.findByCourse(course);
        return userMapper.toEntityDtoList(studentList);
    }

    public List<StudentResponseDto> findByAge(Integer age){
        List<Student> studentList = studentRepository.findByAge(age);
        return userMapper.toEntityDtoList(studentList);
    }

    public List<StudentResponseDto> findByAgeGreaterThanEqual(Integer age){
        List<Student> studentList = studentRepository.findByAgeGreaterThanEqual(age);
        return userMapper.toEntityDtoList(studentList);
    }

    public List<StudentResponseDto> findByAgeLessThanEqual(Integer age){
        List<Student> studentList = studentRepository.findByAgeLessThanEqual(age);
        return userMapper.toEntityDtoList(studentList);
    }

    public List<StudentResponseDto> findByCourseContainingIgnoreCase(String course){
        List<Student> studentList = studentRepository.findByCourseContainingIgnoreCase(course);
        return userMapper.toEntityDtoList(studentList);
    }

    public List<StudentResponseDto> findByNameContainingIgnoreCase(String name) {
        List<Student> studentList = studentRepository.findByNameContainingIgnoreCase(name);
        return userMapper.toEntityDtoList(studentList);
    }
}
