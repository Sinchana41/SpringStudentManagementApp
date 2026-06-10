package com.example.studentmanagement.repository;

import com.example.studentmanagement.dto.CommonDto;
import com.example.studentmanagement.dto.StudentDto;
import com.example.studentmanagement.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Long> {

    @Query(value = "SELECT * FROM student WHERE student_name =?",nativeQuery = true)
    StudentEntity getStudentByName(String name);
}
