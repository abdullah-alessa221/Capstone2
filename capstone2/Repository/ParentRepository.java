package com.example.capstone2.Repository;

import com.example.capstone2.Model.Parent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ParentRepository extends JpaRepository<Parent,Integer> {

    Parent getParentById(Integer id);
}
