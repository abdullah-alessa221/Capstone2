package com.example.capstone2.Repository;


import com.example.capstone2.Model.Cafeteria;
import com.example.capstone2.Model.School;
import com.example.capstone2.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SchoolRepository extends JpaRepository<School,Integer> {

    School getSchoolById(Integer id);





}
