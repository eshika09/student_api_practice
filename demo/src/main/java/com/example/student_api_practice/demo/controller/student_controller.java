package com.example.student_api_practice.demo.controller;

import com.example.student_api_practice.demo.entity.UserResponse;
import com.example.student_api_practice.demo.entity.stud;
import com.example.student_api_practice.demo.service.stud_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/controller")
public class student_controller {
    @Autowired
    private stud_service studService;

    @PostMapping("/addStudent")
    public UserResponse createEntry(@RequestBody stud s){
        return studService.createEntry(s);
    }
    //All Students
    @GetMapping("/fetchAllStudent")
    public List<UserResponse> getAllStudent(){
        return studService.getAllStudent();
    }
    //fetch students by id
    @GetMapping("/fetchStudentbyId/{id}")
    public stud getStudentByID(@PathVariable Long id){
        if(studService.getStudentbyId(id).isPresent()){
            return (stud) studService.getStudentbyId(id).get();
        }
        else{
            return null;
        }
    }
    @PutMapping("/updateStudent/{id}")
    public UserResponse updateStudent(@PathVariable Long id, @RequestBody stud s){
        return studService.updateStudent(id, s);
    }
    @DeleteMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable Long id){
        String response=studService.deleteStudent(id);
        return response;
    }
}
