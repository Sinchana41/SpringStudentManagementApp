package com.example.studentmanagement.serviceimpl;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.StudentEntity;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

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

    @Override
    public CommonDto<StudentDto> getStudentById(Long id) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();

        try{

          Optional<StudentEntity>  optional= studentRepository.findById(id);
          StudentEntity entity = optional.get();

          StudentDto studentDto = new StudentDto();
          studentDto.setStudentName(entity.getStudentName());
          studentDto.setStudentAge(entity.getStudentAge());
          studentDto.setStudentMarks(entity.getStudentMarks());;
          studentDto.setStudentDepartment(entity.getStudentDepartment());

          studentDtoCommonDto.setData(studentDto);

          studentDtoCommonDto.setMeassage("Student data fetched successfully");

        } catch (Exception e) {
          studentDtoCommonDto.setMeassage(e.toString());
        }


        return studentDtoCommonDto;
    }
}
