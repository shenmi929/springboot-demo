package com.zlj.springbootdemo.controller;

import com.zlj.springbootdemo.entity.Student;
import com.zlj.springbootdemo.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student){
        if(studentService.addStudent(student)){
            return "添加成功";
        }else{
            return "添加失败";
        }
    }

    @GetMapping("/students")
    public List<Student> getStudents() {
        return studentService.findAll();
    }

    @GetMapping("/students/{id}")
    public Student student(@PathVariable String id){
        return studentService.findById(id);
    }

    @DeleteMapping("/students/{id}")
    public String deleteStudent(@PathVariable String id){
        if(studentService.deleteById(id)){
            return "删除成功";
        }else{
            return "学生不存在";
        }
    }

    @PutMapping("/students/{id}")
    public String updateStudent(@RequestBody Student student){
        if(studentService.updateById(student)){
            return "修改成功";
        }else{
            return "学生不存在";
        }
    }
}