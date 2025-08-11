package com.example.capstone2.Repository;

import com.example.capstone2.Model.Complaint;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ComplaintRepository extends JpaRepository<Complaint, Integer> {

    List<Complaint> findByParentId(Integer parentId);

    List<Complaint> findBySchoolId(Integer schoolId);

    List<Complaint> findByCafeteriaId(Integer cafeteriaId);

    Integer countByCafeteriaId(Integer id);
}
