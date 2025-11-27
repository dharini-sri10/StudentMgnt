package com.ssm.studentmgnt.repository;

import com.ssm.studentmgnt.entity.StudentEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface StudentRepository extends MongoRepository<StudentEntity,String>{
     @Override
     Optional<StudentEntity> findById(String s);
}