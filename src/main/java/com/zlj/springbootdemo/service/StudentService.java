package com.zlj.springbootdemo.service;

import com.zlj.springbootdemo.common.BusinessException;
import com.zlj.springbootdemo.dao.StudentDao;
import com.zlj.springbootdemo.entity.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class StudentService {
    private final StudentDao studentDao;

    public StudentService(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public List<Student> findAll() {
        return studentDao.findAll();
    }

    public Student findById(String id) {
        Student student = studentDao.findById(id);
        if (student == null) {
            log.warn("查询学生失败，学号不存在: {}", id);
            throw new BusinessException("学生不存在");
        }
        log.info("查询学生成功: {}", id);
        return student;
    }

    public void addStudent(Student student) {
        boolean success = studentDao.addStudent(student);
        if (!success) {
            log.error("添加学生失败: {}", student.getId());
            throw new BusinessException("添加失败");
        }
        log.info("添加学生成功: {}", student.getId());
    }

    public void deleteById(String id) {
        boolean success = studentDao.deleteById(id);
        if (!success) {
            log.warn("删除学生失败，学号不存在: {}", id);
            throw new BusinessException("学生不存在");
        }
        log.info("删除学生成功: {}", id);
    }

    public void updateById(Student student) {
        boolean success = studentDao.updateStudent(student);
        if (!success) {
            log.warn("修改学生失败，学号不存在: {}", student.getId());
            throw new BusinessException("学生不存在");
        }
        log.info("修改学生成功: {}", student.getId());
    }
}
