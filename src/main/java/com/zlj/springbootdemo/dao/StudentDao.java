package com.zlj.springbootdemo.dao;

import com.zlj.springbootdemo.entity.Student;
import com.zlj.springbootdemo.mapper.StudentMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentDao {
    private final StudentMapper studentMapper;

    public StudentDao(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    public List<Student> findAll() {
        return studentMapper.findAll();
    }

    public Student findById(String id) {
        return studentMapper.findById(id);
    }

    public boolean addStudent(Student student) {
        return studentMapper.addStudent(student) > 0;
    }

    public boolean deleteById(String id) {
        return studentMapper.deleteById(id) > 0;
    }

    public boolean updateStudent(Student student) {
        return studentMapper.updateStudent(student) > 0;
    }
}
