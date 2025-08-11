package com.example.capstone2.Controller;

import com.example.capstone2.Api.ApiResponse;
import com.example.capstone2.Model.Complaint;
import com.example.capstone2.Service.ComplaintService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/complaints")
@AllArgsConstructor
public class ComplaintController {

    private final ComplaintService complaintService;

    @PostMapping("/submit")
    public ResponseEntity<?> submitComplaint(@Valid @RequestBody Complaint complaint) {
        complaintService.submitComplaint(complaint);
        return ResponseEntity.status(200).body(new ApiResponse("Submitted Successfully"));
    }

    @GetMapping("/parent/{parentId}")
    public ResponseEntity<?> getComplaintsByParent(@PathVariable Integer parentId) {
       return ResponseEntity.status(200).body(complaintService.getComplaintsByParent(parentId));
    }

    @GetMapping("/school/{schoolId}")
    public ResponseEntity<?> getComplaintsBySchool(@PathVariable Integer schoolId) {
        return ResponseEntity.status(200).body(complaintService.getComplaintsBySchool(schoolId));
    }

    @GetMapping("/cafeteria/{cafeteriaId}")
    public ResponseEntity<?> getComplaintsByCafeteria(@PathVariable Integer cafeteriaId) {
        return ResponseEntity.status(200).body(cafeteriaId);
    }



    @GetMapping("/count/by-cafeteria/{cafeteriaId}")
    public ResponseEntity<Integer> getComplaintCountByCafeteria(@PathVariable Integer cafeteriaId) {
        int count = complaintService.countComplaintsByCafeteria(cafeteriaId);
        return ResponseEntity.ok(count);
    }

}
