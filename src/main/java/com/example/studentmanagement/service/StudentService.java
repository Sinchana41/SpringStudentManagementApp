package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;

public interface StudentService {

    CommonDto<StudentDto> insert(StudentDto studentDto);

    CommonDto<StudentDto> getStudentById(Long id);

    CommonDto<StudentDto> getStudentByName(String name);

    CommonDto<StudentDto> getStudents();

    CommonDto<StudentDto> updateStudentById(Long id, StudentDto studentDto);

    CommonDto<StudentDto> deleteStudentById(Long id);
}
