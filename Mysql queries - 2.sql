create database EmployeeDetails;
use EmployeeDetails;

create table emp (
empcode int,
empname varchar(255),
empage int,
esalary int 
);
insert into  emp (empcode, empname, empage, esalary) values
(101, 'Jenny', 25, 10000),
(102, 'Jacky', 30, 20000),
(103, 'Joe', 20, 40000),
(104, 'John', 40, 80000),
(105, 'Shameer', 25, 90000);

select * from emp;