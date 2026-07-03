package com.zlj.springbootdemo.dao;

import com.zlj.springbootdemo.entity.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class StudentDao {
    private final JdbcTemplate jdbcTemplate;

    public StudentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<Student> findAll(){
        String sql = "select * from student";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Student.class));
    }

    public Student findById(String id){
        String sql = "select * from student where id = ?";
        List<Student> list = jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Student.class),
                id
        );
        if(list.isEmpty()){
            return null;
        }
        return list.get(0);
    }

    public boolean addStudent(Student student){
        String sql = "insert into student(id,name,age,score) values (?,?,?,?)";
        int rows = jdbcTemplate.update(
                sql,student.getId(),student.getName(),student.getAge(),student.getScore());
        return rows > 0;
    }

    public boolean deleteById(String id){
        String sql = "delete from student where id = ?";
        int rows = jdbcTemplate.update(sql,id);
        return rows > 0;
    }

    public boolean updateStudent(Student student){
        String sql = "update student set name = ?, age = ?,score = ? where id = ?";
        int rows = jdbcTemplate.update(
                sql,student.getName(),student.getAge(),student.getScore(),student.getId());
        return rows > 0;
    }
}
