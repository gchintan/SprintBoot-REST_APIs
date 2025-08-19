package com.chintan.springboot_rest_api.controller;

import com.chintan.springboot_rest_api.bean.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/students")
public class StudentController {

    // http://localhost:8080/student
    @GetMapping("student")
    public ResponseEntity<Student> getStudent(){
        Student student = new Student(1, "Singh", "Abhishek");
        return ResponseEntity.ok()
                .header("custom-header", "abhi")
                .body(student);
    }

    // http://localhost:8080/students/studentList
    @GetMapping("studentList")
    public ResponseEntity<List<Student>> studentsList(){
        List<Student> students = new ArrayList<>();
        students.add(new Student(1,"Singh","Arijit"));
        students.add(new Student(2,"Singh","Sonu"));
        students.add(new Student(3,"Singh","Armaan"));
        students.add(new Student(4,"Singh","Vishal"));

        return ResponseEntity.ok(students);
    }

    // Spring BOOT REST API with Path Variable
    // {id} - URI template variable
    // http://localhost:8080/students/1/singh/abhishek
    @GetMapping("{id}/{lastName}/{firstName}")
    public ResponseEntity<Student> studentPathVariable(@PathVariable int id,@PathVariable String lastName,@PathVariable String firstName){
        Student student = new Student(id,lastName,firstName);
        return ResponseEntity.ok(student);
    }

    // Spring boot REST API with Request Param
    //  http://localhost:8080/students/query?id=1&firstName=Abhishek&lastName=Singh
    @GetMapping("query")
    public ResponseEntity<Student> studentRequestParam(@RequestParam int id, @RequestParam String firstName, @RequestParam String lastName){
        Student student = new Student(id,firstName,lastName);
        return ResponseEntity.ok(student);
    }

    // Spring boot REST API that handles HTTP POST Request - creating new resource
    // @PostMapping and @RequestBody
    @PostMapping("create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        return new ResponseEntity<>(student,HttpStatus.CREATED);

    }

    // Spring boot REST API that handles HTTP PUT Request - updating existing resource
    @PutMapping("{id}/update")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student, @PathVariable int id){
        return ResponseEntity.ok(student);
    }

    // Spring boot REST API that handles HTTP DELETE Request - deleting the existing resource
    @DeleteMapping("{id}/delete")
    public String deleteStudent(@PathVariable int id){
        return "Deleted";
    }

}
