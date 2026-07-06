create database if not exists springboot_student;

use springboot_student;

create table if not exists student (
                                       id varchar(20) primary key,
    name varchar(50),
    age int,
    score double
    );

insert into student values ('1', '张三', 22, 99);
insert into student values ('2', '李四', 20, 100);