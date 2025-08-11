package com.example.capstone2.Service;

import com.example.capstone2.Api.ApiException;
import com.example.capstone2.Model.Complaint;
import com.example.capstone2.Repository.ComplaintRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ComplaintService {

    private final ComplaintRepository complaintRepository;

    public void submitComplaint(Complaint complaint) {
        complaint.setCreatedAt(LocalDateTime.now());
       complaintRepository.save(complaint);
    }

    public List<Complaint> getComplaintsByParent(Integer parentId) {
        return complaintRepository.findByParentId(parentId);
    }

    public List<Complaint> getComplaintsBySchool(Integer schoolId) {
        return complaintRepository.findBySchoolId(schoolId);
    }



    public Integer countComplaintsByCafeteria(Integer cafeteriaId) {
        return complaintRepository.countByCafeteriaId(cafeteriaId);
    }
}
