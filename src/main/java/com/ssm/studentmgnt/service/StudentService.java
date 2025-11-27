package com.ssm.studentmgnt.service;

import com.ssm.studentmgnt.dto.StudentDto;
import com.ssm.studentmgnt.entity.StudentEntity;
import com.ssm.studentmgnt.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service

public class StudentService{
    @Autowired
    private StudentRepository studentRepository;

    public void addStudent(StudentDto studentDto){
        System.out.println("request reached" + studentDto);

        StudentEntity studentEntity = StudentEntity.builder().name(studentDto.getName()).age(studentDto.getAge()).dept(studentDto.getDept()).build();
        studentRepository.save(studentEntity);
    }

    public StudentDto getStudent(String id){
        Optional<StudentEntity> optionalStudentEntity = studentRepository.findById(id);
        if (optionalStudentEntity.isPresent()){
            StudentEntity studentEntity = optionalStudentEntity.get();
            return (StudentDto.builder().name(studentEntity.getName()).age(studentEntity.getAge()).dept(studentEntity.getDept()).build());
        }
        return null;
    }

    public void updateStudent(String id, StudentDto studentDto){
        Optional<StudentEntity> optionalStudentEntity = studentRepository.findById(id);
        if(optionalStudentEntity.isPresent()){
            StudentEntity studentEntity = optionalStudentEntity.get();
            studentEntity.setName(studentDto.getName());
            studentEntity.setAge(studentDto.getAge());
            studentEntity.setDept(studentDto.getDept());
            studentRepository.save(studentEntity);
        }
        else{
            System.out.println("no student is present");
        }
    }

    public void deleteStudent(String id){
        Optional<StudentEntity> optionalStudentEntity = studentRepository.findById(id);
        studentRepository.delete(optionalStudentEntity.get());
    }
}

