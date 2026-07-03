package com.zlj.springbootdemo.service;

import com.zlj.springbootdemo.dao.StudentDao;
import com.zlj.springbootdemo.entity.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> findAll(){
        return studentDao.findAll();
    }

    public Student findById(String id){
        return studentDao.findById(id);
    }

    public boolean addStudent(Student student){
        return studentDao.addStudent(student);
    }

    public boolean deleteById(String id){
        return studentDao.deleteById(id);
    }

    public boolean updateById(Student student){
        return studentDao.updateStudent(student);
    }
}
