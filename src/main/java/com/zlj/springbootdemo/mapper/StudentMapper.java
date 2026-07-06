package com.zlj.springbootdemo.mapper;

import com.zlj.springbootdemo.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> findAll();

    Student findById(@Param("id") String id);

    int addStudent(Student student);

    int deleteById(@Param("id") String id);

    int updateStudent(Student student);
}
