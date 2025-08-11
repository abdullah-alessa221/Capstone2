package com.example.capstone2.Controller;

import com.example.capstone2.Api.ApiResponse;
import com.example.capstone2.Model.School;
import com.example.capstone2.Repository.SchoolRepository;
import com.example.capstone2.Service.SchoolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/school")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    @PostMapping("/add")
    public ResponseEntity<?> addSchool(@Valid @RequestBody School school, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        schoolService.addSchool(school);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllSchools(){
        return ResponseEntity.status(200).body((schoolService.getSchool()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSchool(@PathVariable Integer id,@Valid @RequestBody School school, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        schoolService.updateSchool(id,school);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteSchool(@PathVariable Integer id){
        schoolService.deleteSchool(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }








    //=========================================== Extra Endpoints ==============================================================================================================================================
//1
    @GetMapping("/get-school-cafeteria/{schoolId}")
    public ResponseEntity<?> getSchoolCafeteria(@PathVariable Integer schoolId){
            return ResponseEntity.status(200).body(schoolService.getSchoolCafeteria(schoolId));

    }

    //2
    @GetMapping("/get-subscribed-student/{schoolId}")
    public ResponseEntity<?> getAllSubscribedStudents(@PathVariable Integer schoolId){
        return ResponseEntity.status(200).body(schoolService.getAllSubscribedStudents(schoolId));
    }
}
