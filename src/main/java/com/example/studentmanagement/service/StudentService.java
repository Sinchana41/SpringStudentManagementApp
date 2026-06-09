package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;

public interface StudentService {

    CommonDto<StudentDto> insert(StudentDto studentDto);

    CommonDto<StudentDto> getStudentById(Long id);
}
