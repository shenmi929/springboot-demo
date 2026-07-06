package com.zlj.springbootdemo.controller;

import com.zlj.springbootdemo.common.Result;
import com.zlj.springbootdemo.entity.Student;
import com.zlj.springbootdemo.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "学生管理", description = "学生 CRUD 接口")
@Validated
@RestController
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Operation(summary = "添加学生")
    @PostMapping("/students")
    public Result<Void> addStudent(@RequestBody @Valid Student student) {
        studentService.addStudent(student);
        return Result.success();
    }

    @Operation(summary = "查询全部学生")
    @GetMapping("/students")
    public Result<List<Student>> getStudents() {
        return Result.success(studentService.findAll());
    }

    @Operation(summary = "根据学号查询学生")
    @GetMapping("/students/{id}")
    public Result<Student> getStudent(@PathVariable @NotBlank(message = "学号不能为空") String id) {
        return Result.success(studentService.findById(id));
    }

    @Operation(summary = "根据学号删除学生")
    @DeleteMapping("/students/{id}")
    public Result<Void> deleteStudent(@PathVariable @NotBlank(message = "学号不能为空") String id) {
        studentService.deleteById(id);
        return Result.success();
    }

    @Operation(summary = "根据学号修改学生")
    @PutMapping("/students/{id}")
    public Result<Void> updateStudent(@PathVariable @NotBlank(message = "学号不能为空") String id,
                                     @RequestBody @Valid Student student) {
        student.setId(id);
        studentService.updateById(student);
        return Result.success();
    }
}
