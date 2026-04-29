package com.arjun.dbbackup.controller;

import com.arjun.dbbackup.model.Student;
import com.arjun.dbbackup.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
@CrossOrigin
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service = service;
    }

    @PostMapping("/save")
    public Student save(@RequestBody Student student,
                        @RequestParam String db){

        return service.save(student, db);
    }

    @GetMapping("/email/{email}")
    public List<Student> getByEmail(@PathVariable String email,
                                    @RequestParam String db){

        return service.getByEmail(email, db);
    }

}