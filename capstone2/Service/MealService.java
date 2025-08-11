package com.example.capstone2.Service;

import com.example.capstone2.Api.ApiException;
import com.example.capstone2.Model.Cafeteria;
import com.example.capstone2.Model.Meal;
import com.example.capstone2.Repository.CafeteriaRepository;
import com.example.capstone2.Repository.MealRepository;
import com.example.capstone2.Repository.SchoolRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MealService {

    private final CafeteriaRepository cafeteriaRepository;
    private final MealRepository mealRepository;

    public void addMeal(Meal meal){
        if(!cafeteriaRepository.existsById(meal.getCafeteriaId())){
            throw new ApiException(" Not found!");
        }

        mealRepository.save(meal);

    }

    public List<Meal> getAllMeal(){
        return mealRepository.findAll();
    }

    public void updateMeal(Integer id,Meal meal){
        Meal oldMeal = mealRepository.getMealsById(id);

        if (oldMeal == null) {
            throw new ApiException("Not found");
        }

        oldMeal.setName(meal.getName());
        oldMeal.setPrice(meal.getPrice());
        oldMeal.setIngredient(meal.getIngredient());
        oldMeal.setAvailability(meal.getAvailability());
        oldMeal.setCafeteriaId(meal.getCafeteriaId());

        mealRepository.save(oldMeal);
    }

    public void deleteMeal(Integer id){
        Meal meal = mealRepository.getMealsById(id);

        if (meal == null) {
            throw new ApiException("Not Found");
        }

        mealRepository.delete(meal);
    }
}
