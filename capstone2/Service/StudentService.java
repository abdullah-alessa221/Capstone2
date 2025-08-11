package com.example.capstone2.Service;

import com.example.capstone2.Api.ApiException;
import com.example.capstone2.Model.Parent;
import com.example.capstone2.Model.Student;
import com.example.capstone2.Model.Subscription;
import com.example.capstone2.Repository.ParentRepository;
import com.example.capstone2.Repository.SchoolRepository;
import com.example.capstone2.Repository.StudentRepository;
import com.example.capstone2.Repository.SubscriptionRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.LinkedTransferQueue;

@Service
@AllArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final SchoolRepository schoolRepository;
    private final SubscriptionRepository subscriptionRepository;

    public void addStudent(Student student){
        if(!schoolRepository.existsById(student.getSchoolId())){
            throw new ApiException("School id not found!");
        }


        studentRepository.save(student);

    }

    public List<Student> getAllStudent(){
        return studentRepository.findAll();
    }

    public void updateStudent(Integer id,Student student){
        Student oldStudent = studentRepository.getStudentById(id);

        if (oldStudent == null) {
            throw new ApiException("Not found");
        }

        oldStudent.setName(student.getName());
        oldStudent.setLevel(student.getLevel());
        oldStudent.setSchoolId(student.getSchoolId());

        studentRepository.save(oldStudent);
    }

    public void deleteStudent(Integer id){
        Student student = studentRepository.getStudentById(id);

        if (student == null) {
            throw new ApiException("Not Found");
        }

        studentRepository.delete(student);
    }






    //================================================ Extra Endpoints ==============================================================

    public Subscription getSubscriptionByStudentId(Integer id){
        Subscription studentSubscription = subscriptionRepository.getSubscriptionByStudentId(id);

        if (studentSubscription == null) {
            throw new ApiException("There is no subscription");
        }

        return studentSubscription;
    }
}
