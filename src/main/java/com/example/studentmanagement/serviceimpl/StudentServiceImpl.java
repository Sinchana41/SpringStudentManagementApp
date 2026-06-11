package com.example.studentmanagement.serviceimpl;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.StudentEntity;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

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

    @Override
    public CommonDto<StudentDto> getStudentByName(String name) {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();
        try{
          StudentEntity entity =  studentRepository.getStudentByName(name);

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

    @Override
    public CommonDto<StudentDto> getStudents() {

        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();
        try{
            List<StudentEntity> studentEntities = studentRepository.findAll();

            List<StudentDto> studentDtos = new ArrayList<>();

            for (StudentEntity entity : studentEntities){

                StudentDto studentDto = new StudentDto();
                studentDto.setStudentName(entity.getStudentName());
                studentDto.setStudentAge(entity.getStudentAge());
                studentDto.setStudentMarks(entity.getStudentMarks());;
                studentDto.setStudentDepartment(entity.getStudentDepartment());

                studentDtos.add(studentDto);


                studentDtoCommonDto.setDataList(studentDtos);

                studentDtoCommonDto.setMeassage("Student data fetched successfully");
            }


        } catch (Exception e) {
            studentDtoCommonDto.setMeassage(e.toString());
        }

   return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> updateStudentById(Long id, StudentDto studentDto) {
        CommonDto<StudentDto> studentDtoCommonDto = new CommonDto<>();
        try{

          Optional<StudentEntity> optional = studentRepository.findById(id);

          StudentEntity entity = optional.get();

          if(optional.isPresent()){

              entity.setStudentName(studentDto.getStudentName());
              entity.setStudentAge(studentDto.getStudentAge());
              entity.setStudentMarks(studentDto.getStudentMarks());
              entity.setStudentDepartment(studentDto.getStudentDepartment());
              studentRepository.save(entity);
          }
        studentDtoCommonDto.setMeassage("Data updated successfully");
        } catch (Exception e) {
           studentDtoCommonDto.setMeassage(e.toString());
        }
        return studentDtoCommonDto;
    }

    @Override
    public CommonDto<StudentDto> deleteStudentById(Long id) {

       CommonDto<StudentDto>   studentDtoCommonDto = new CommonDto<>();
       try{
           Optional<StudentEntity> optional = studentRepository.findById(id);

           StudentEntity entity = optional.get();

           if(optional.isPresent()){
               studentRepository.delete(entity);

               studentDtoCommonDto.setMeassage("data deleted successfully");
           }


       }catch (Exception e){
           studentDtoCommonDto.setMeassage(e.toString());
       }

        return studentDtoCommonDto;
    }
}
