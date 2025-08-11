package com.example.capstone2.Service;

import com.example.capstone2.Api.ApiException;
import com.example.capstone2.Model.Cafeteria;
import com.example.capstone2.Model.School;
import com.example.capstone2.Model.Student;
import com.example.capstone2.Model.Subscription;
import com.example.capstone2.Repository.CafeteriaRepository;
import com.example.capstone2.Repository.SchoolRepository;
import com.example.capstone2.Repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class SchoolService {

    private final SchoolRepository schoolRepository;
    private final CafeteriaRepository cafeteriaRepository;
    private final SubscriptionService subscriptionService;
    private final StudentRepository studentRepository;

    public void addSchool(School school){
        schoolRepository.save(school);
    }

    public List<School> getSchool(){
        return schoolRepository.findAll();
    }

    public void updateSchool(Integer id, School school){
        School oldSchool = schoolRepository.getSchoolById(id);

        if(oldSchool == null){
            throw new ApiException("Not Found");
        }

        oldSchool.setName(school.getName());
        oldSchool.setLocation(school.getLocation());

        schoolRepository.save(oldSchool);
    }

    public void deleteSchool(Integer id){
        School school = schoolRepository.getSchoolById(id);

        if(school == null){
            throw new ApiException("Not Found");
        }

        schoolRepository.delete(school);
    }








    //=========================================== Extra Endpoints =============================================================================================

    public Cafeteria getSchoolCafeteria(Integer schoolId) {
        School school = schoolRepository.getSchoolById(schoolId);
        if (school == null) {
            throw new ApiException("School Not Found");
        }

        Cafeteria cafeteria = cafeteriaRepository.findBySchoolId(schoolId);
        if (cafeteria == null) {
            throw new ApiException("Cafeteria for school " + schoolId + " not found");
        }

        return cafeteria;
    }

    public List<Student> getAllSubscribedStudents(Integer id) {

        List<Subscription> subscriptions = subscriptionService.getAllSubscriptions();
        List<Student> allStudent = studentRepository.getAllStudentsBySchoolId(id);

        if (subscriptions.isEmpty()) {
            throw new ApiException("Sorry, there are no subscriptions");
        }
        if (allStudent.isEmpty()) {
            throw new ApiException("Sorry, there are no students in this school");
        }

        List<Student> subscribedStudents = new ArrayList<>();

        for (Student student : allStudent) {
            for (Subscription subscription : subscriptions) {
                if (student.getId().equals(subscription.getStudentId())) {
                    subscribedStudents.add(student);

                }
            }
        }

        if (subscribedStudents.isEmpty()) {
            throw new ApiException("Sorry, there is no subscribed student in this school");
        }

        return subscribedStudents;
    }
}
