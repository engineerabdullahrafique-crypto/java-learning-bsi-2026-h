show databases;
drop database jdbctask2;

create database jdbctask2;
USE jdbctask2;

create table student(
id int primary key auto_increment,
name varchar(50),
gender varchar(6)
);

select * from student;