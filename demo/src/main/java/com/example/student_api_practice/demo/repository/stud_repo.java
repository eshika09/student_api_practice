package com.example.student_api_practice.demo.repository;

import com.example.student_api_practice.demo.entity.stud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface stud_repo extends JpaRepository<stud, Long> {

}