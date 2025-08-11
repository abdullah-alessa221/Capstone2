package com.example.capstone2.Repository;

import com.example.capstone2.Model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SubscriptionRepository extends JpaRepository<Subscription, Integer> {

    Subscription getSubscriptionById(Integer id);

    @Query("select s from Subscription s where s.studentId=?1 ")
    Subscription getSubscriptionByStudentId(Integer id);


}
