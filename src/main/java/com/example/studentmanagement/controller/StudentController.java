package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @PostMapping("/students")
    public ResponseEntity<CommonDto<StudentDto>> insert(@RequestBody StudentDto studentDto){

        CommonDto<StudentDto> studentDtoCommonDto = studentService.insert(studentDto);

        return  new ResponseEntity<>(studentDtoCommonDto, HttpStatus.CREATED);
    }
}
