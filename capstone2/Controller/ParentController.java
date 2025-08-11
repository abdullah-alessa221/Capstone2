package com.example.capstone2.Controller;

import com.example.capstone2.Api.ApiResponse;
import com.example.capstone2.Model.Parent;
import com.example.capstone2.Model.Student;
import com.example.capstone2.Service.ParentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/parent")
@RequiredArgsConstructor
public class ParentController {


    private final ParentService parentService;

    @PostMapping("/add")
    public ResponseEntity<?> addParent(@Valid @RequestBody Parent parent, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        parentService.addParent(parent);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllParent(){
        return ResponseEntity.status(200).body((parentService.getAllParent()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateParent(@PathVariable Integer id,@Valid @RequestBody Parent parent, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        parentService.updateParent(id,parent);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteParent(@PathVariable Integer id){
        parentService.deleteParent(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }




    //============================================================== Extra Endpoints ===============================================================================

    //13
    @PutMapping("/add-balance/{parentId}/{balance}")
    public ResponseEntity<?> aadBalance(@PathVariable Integer parentId, @PathVariable Double balance){

        parentService.addBalance(parentId,balance);

        return ResponseEntity.status(200).body(new ApiResponse("Balance Added Successfully"));
    }
}
