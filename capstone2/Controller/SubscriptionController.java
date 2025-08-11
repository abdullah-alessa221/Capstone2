package com.example.capstone2.Controller;

import com.example.capstone2.Api.ApiResponse;
import com.example.capstone2.Model.MealSchedule;
import com.example.capstone2.Model.Student;
import com.example.capstone2.Model.Subscription;
import com.example.capstone2.Service.SubscriptionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/subscription")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllSubscriptions(){
        return ResponseEntity.status(200).body((subscriptionService.getAllSubscriptions()));
    }


    //======================================== Extra Endpoints ================================================
    //4
    @PostMapping("/add")
    public ResponseEntity<?> newSubscription(@Valid @RequestBody Subscription subscription, Errors errors){

        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        subscriptionService.newSubscription(subscription);
        return ResponseEntity.status(200).body(new ApiResponse("Added Successfully"));
    }

    //5
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateSubscription(@PathVariable Integer id,@Valid @RequestBody Subscription subscription, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }

        subscriptionService.updateSubscription(id,subscription);
        return ResponseEntity.status(200).body(new ApiResponse("Updated Successfully"));
    }

    //6
    @DeleteMapping("/cancel/{id}")
    public ResponseEntity<?> cancelSubscription(@PathVariable Integer id) {
        subscriptionService.cancelSubscription(id);
        return ResponseEntity.status(200).body(new ApiResponse("Subscription cancelled successfully"));
    }

    //7
    @PutMapping("/pause/{id}")
    public ResponseEntity<?> pauseSubscription(@PathVariable Integer id) {
        subscriptionService.pauseSubscription(id);
        return ResponseEntity.status(200).body(new ApiResponse("Subscription paused successfully"));
    }

    //8
    @PutMapping("/activate/{id}")
    public ResponseEntity<?> activateSubscription(@PathVariable Integer id) {
        subscriptionService.activateSubscription(id);
        return ResponseEntity.status(200).body(new ApiResponse("Subscription activated successfully"));
    }
    //9
    @PostMapping("/schedule/{subscriptionId}")
    public ResponseEntity<?> addSchedule(@PathVariable Integer subscriptionId, @RequestBody List<MealSchedule> scheduleList) {
        subscriptionService.addMealScheduleToSubscription(subscriptionId, scheduleList);
        return ResponseEntity.ok("Schedule added successfully");
    }

    @GetMapping("/subscriptions/meal-schedule/{subscriptionId}")
    public ResponseEntity<List<MealSchedule>> getMealSchedule(@PathVariable Integer subscriptionId) {
        List<MealSchedule> scheduleList = subscriptionService.getMealScheduleBySubscriptionId(subscriptionId);
        return ResponseEntity.ok(scheduleList);
    }

    @GetMapping("/subscribers/count/{cafeteriaId}")
    public ResponseEntity<Integer> getSubscribersCount(@PathVariable Integer cafeteriaId) {
        int count = subscriptionService.getNumberOfStudentsSubscribedToCafeteria(cafeteriaId);
        return ResponseEntity.ok(count);
    }

}
