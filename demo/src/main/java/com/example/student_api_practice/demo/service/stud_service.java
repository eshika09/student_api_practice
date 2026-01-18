package com.example.student_api_practice.demo.service;

import com.example.student_api_practice.demo.entity.UserResponse;
import com.example.student_api_practice.demo.entity.stud;
import com.example.student_api_practice.demo.repository.stud_repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class stud_service {
    @Autowired
    private stud_repo studRepo;

    public UserResponse createEntry(stud s) {
        stud savedstudent=studRepo.save(s);
        UserResponse dto=new UserResponse();
        dto.setRollno(savedstudent.getRollno());
        dto.setName(savedstudent.getName());
        dto.setAge(savedstudent.getAge());
        return dto;
    }

    public List<UserResponse> getAllStudent() {
        List<stud> students=studRepo.findAll();
        List<UserResponse> responseList=new ArrayList<>();
        for(stud s: students){
            UserResponse dto=new UserResponse();
            dto.setRollno(s.getRollno());
            dto.setAge(s.getAge());
            responseList.add(dto);
        }return responseList;
    }

    public Optional getStudentbyId(Long rollno) {
        return studRepo.findById(rollno);
    }

    public UserResponse updateStudent(Long rollno, stud s) {
        Optional<stud> existingStudent=studRepo.findById(rollno);
        if(existingStudent.isPresent()){
            stud updatedStudent=(stud)existingStudent.get();
            updatedStudent.setAge(s.getAge());
            updatedStudent.setName(s.getName());
            updatedStudent.setGrade(s.getGrade());
            stud savedstud= studRepo.save(updatedStudent);

            UserResponse dto = new UserResponse();
            dto.setRollno(savedstud.getRollno());
            dto.setName(savedstud.getName());
            dto.setAge(savedstud.getAge());
            return dto;
        }return null;
    }

    public String deleteStudent(Long id) {
        Optional<stud> existingStud=studRepo.findById(id);
        if(existingStud.isPresent()){
            studRepo.deleteById(id);
            return "Student deleted";
        }
        else{
            return "Student not found";
        }
    }
}
