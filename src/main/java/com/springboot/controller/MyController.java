package com.springboot.controller;

import com.springboot.entity.Employee;
import com.springboot.repo.Employeerepo;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class MyController {
    @GetMapping("/getName")
    public ResponseEntity<String> getName() {
        String name = "Abc";
        return new ResponseEntity<>(name, HttpStatus.OK);
    }


    @GetMapping("/getEmployee")
    public ResponseEntity<Employee> getname() {
        Employee e = new Employee();
        e.setId(101);
        e.setFname("Akash");
        e.setLname("Rajbhoj");
        e.setCity("Pune");
        return new ResponseEntity<>(e, HttpStatus.OK);
    }
//   public ResponseEntity <List<String>> myList()
//    {
//        String name1 = "Rahul";
//        String name2 = "pavan";
//        String name3 = "om";
//        String name4 = "ravan";
//        String name5 = "savan";
//        String name6 = "karan";

//        List<String> list1= Arrays.asList(name1,name2,name3,name4,name5,name6);
//        return new ResponseEntity<>(list1, HttpStatus.OK);

//        String name="Akash";
//    List<String> myList = Arrays.asList("Akash", "pavan", "Rahul");
//return new ResponseEntity<>(My List,HttpStatus. OK);


    //Get all data by employee
    @GetMapping("/getAllEmployee")
    public ResponseEntity<List<Employee>> getAllEmployee() {
        List<Employee> employeeList = Employeerepo.getAllEmployee();
        return new ResponseEntity<>(employeeList, HttpStatus.OK);

    }


    //    getemployee data by id
    @GetMapping("/getById/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") int id) {
        List<Employee> employeeList = Employeerepo.getAllEmployee();
        for (Employee e : employeeList) {
            if (id == e.getId()) {
                return new ResponseEntity<>(e, HttpStatus.OK);

            }

        }
        Employee e1 = new Employee();
        return new ResponseEntity<>(e1, HttpStatus.NOT_FOUND);


    }

    //    getcity
    @GetMapping("/getByCity/{city}")
    public ResponseEntity<List<Employee>> getEmployeeByCity(@PathVariable("city") String city) {
        List<Employee> employeeList = Employeerepo.getAllEmployee();
        List<Employee> sortedList = new ArrayList<>();
        for (Employee e : employeeList) {
            if (city.equals(e.getCity())) {
                sortedList.add(e);
            }
        }
        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }


    //sorted city name
    @GetMapping("/sorted")
    public ResponseEntity<List<Employee>> getEmployeeByCity() {
        List<Employee> employeeList = Employeerepo.getAllEmployee();
        List<Employee> sortedList = new ArrayList<>();
        for (Employee e : employeeList) {
            if (e.getCity().equals("Pune")) {
                sortedList.add(e);
            }
        }
        return new ResponseEntity<>(sortedList, HttpStatus.OK);
    }

    /// Another logic sorted list
    @GetMapping("/sortedd")
    public ResponseEntity<List<Employee>> getAllEmployeeByCity(@RequestParam(required = false) String city)
    {
    System.err.println("city value is:"+city);
    List<Employee> employeeList = Employeerepo.getAllEmployee();
    return new ResponseEntity<>(employeeList, HttpStatus.OK);

    }

    /// only one city display in postman
    @GetMapping("/OneListCity")
    public ResponseEntity<List<Employee>> getAllEmployee(@RequestParam(required = false) String city)
    {
        System.err.println("city value is:"+city);
        List<Employee> employeeList = Employeerepo.getAllEmployee();
        if (city!=null) {
            List<Employee> sortedList = new ArrayList<>();
            for (Employee e : employeeList) {
                if (city.equals(e.getCity())) {
                    sortedList.add(e);
                }
            }
            return new ResponseEntity<>(sortedList, HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(employeeList, HttpStatus.OK);
        }

    }

//postman kadna object ghyacha asel tr requestbody
    @PostMapping ("/addEmployee")
    public ResponseEntity<String> addEmployee(@RequestBody Employee emp)
    {

        System.err.println("Employee Object:"+emp);
        return new ResponseEntity<>("Data Save Successfully" ,HttpStatus.OK);
    }


@PostMapping("/addcity")
    public ResponseEntity<String> addCity(@RequestBody Employee emp)
    {
        System.err.println("Employee Object:"+emp);
        return new ResponseEntity<>("Data Save Successfully" ,HttpStatus.OK);
    }

    
}



