create database jdbctask3;
use jdbctask3;

create table student(
id int primary key auto_increment,
fname varchar(30),
lname varchar(30),
age int
);

create table course(
id int primary key auto_increment,
course_name varchar(30)
);

create table student_course(
student_id int,
course_id int,
foreign key(student_id) references student(id),
foreign key(course_id) references course(id)
);

insert into student(id,fname,lname,age)
Values
(1,'tom','cat',15),
(2,'tim','jerry',16),
(3,'kitty','roy',17);

insert into course(id,course_name)
Values
(1,'programming fundamentals'),
(2, 'OOPS'),
(3,'english');

insert into student_course(student_id,course_id)
values
(1,2),
(2,1),
(1,3);

select * from student;
select * from course;
select * from student_course;