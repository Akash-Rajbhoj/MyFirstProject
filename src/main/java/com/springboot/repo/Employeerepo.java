package com.springboot.repo;

import com.springboot.entity.Employee;

import java.util.Arrays;
import java.util.List;

public class Employeerepo
{
    public static List<Employee> getAllEmployee() {
        Employee e1 = new Employee(101, "Akash", "Rajbhoj", "Pune");
        Employee e2 = new Employee(102, "Priya", "Sharma", "Mumbai");
        Employee e3 = new Employee(103, "Rohan", "Patil", "Delhi");
        Employee e4 = new Employee(104, "Sneha", "Kadam", "Bangalore");
        Employee e5 = new Employee(105, "Vikas", "Deshmukh", "Hyderabad");
        Employee e6 = new Employee(106, "Kiran", "Jadhav", "Chennai");
        Employee e7 = new Employee(107, "Anita", "Verma", "Kolkata");
        Employee e8 = new Employee(108, "Suresh", "Yadav", "Ahmedabad");
        Employee e9 = new Employee(109, "Pooja", "Chavan", "Jaipur");
        Employee e10 = new Employee(110, "Rahul", "Singh", "Nagpur");


        List<Employee> employeeList= Arrays.asList(e1,e2,e3,e4,e5,e6,e7,e8,e9,e10);
return employeeList;
    }
}
