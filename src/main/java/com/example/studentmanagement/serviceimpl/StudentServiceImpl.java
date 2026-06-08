package com.example.studentmanagement.serviceimpl;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.StudentEntity;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;


    @Override
    public CommonDto<StudentDto> insert(StudentDto studentDto) {
        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();
        try {

            StudentEntity student = new StudentEntity();

            student.setStudentName(studentDto.getStudentName());
            student.setStudentAge(studentDto.getStudentAge());
            student.setStudentMarks(studentDto.getStudentMarks());
            student.setStudentDepartment(studentDto.getStudentDepartment());

            studentRepository.save(student);

            studentDtoCommonDto.setMeassage("Data inserted successfully");
        } catch (Exception e) {
            studentDtoCommonDto.setMeassage(e.toString());
            studentDtoCommonDto.setStatus("Failed");
        }
        return studentDtoCommonDto;
    }
}
