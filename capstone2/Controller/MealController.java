package com.example.capstone2.Controller;

import com.example.capstone2.Api.ApiResponse;
import com.example.capstone2.Model.Cafeteria;
import com.example.capstone2.Model.Meal;
import com.example.capstone2.Service.MealService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/meal")
@RequiredArgsConstructor
public class MealController {

    private final MealService mealService;

    @PostMapping("/add")
    public ResponseEntity<?> addMeal(@Valid @RequestBody Meal meal, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        mealService.addMeal(meal);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    @GetMapping("/get")
    public ResponseEntity<?> getAllMeal(){
        return ResponseEntity.status(200).body((mealService.getAllMeal()));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateMeal(@PathVariable Integer id,@Valid @RequestBody Meal meal, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        mealService.updateMeal(id,meal);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMeal(@PathVariable Integer id){
        mealService.deleteMeal(id);
        return ResponseEntity.status(200).body(new ApiResponse("Deleted Successfully"));
    }
}
