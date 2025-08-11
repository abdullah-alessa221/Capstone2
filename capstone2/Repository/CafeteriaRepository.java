package com.example.capstone2.Repository;

import com.example.capstone2.Model.Cafeteria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CafeteriaRepository extends JpaRepository<Cafeteria,Integer> {


    Cafeteria getCafeteriaById(Integer id);

    @Query("select c from Cafeteria c where c.schoolId=?1 ")
    Cafeteria findBySchoolId(Integer id);
}
