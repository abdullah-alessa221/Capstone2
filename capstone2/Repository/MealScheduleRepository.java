package com.example.capstone2.Repository;

import com.example.capstone2.Model.MealSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MealScheduleRepository extends JpaRepository<MealSchedule, Integer> {
    List<MealSchedule> findBySubscriptionId(Integer subscriptionId);
}
