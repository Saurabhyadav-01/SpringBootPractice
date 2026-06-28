package com.Ecommerce.sky.Service;

import com.Ecommerce.sky.Entity.Student;
import com.Ecommerce.sky.Repository.StudentRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        student.setIs_deleted(false);
        return studentRepository.save(student);
    }

    public Boolean deleteById(Long id) {
        if (!studentRepository.existsById(id)) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;

    }

    public Optional<Student> getById(Long id) {
        if (studentRepository.existsById(id)) {
            return studentRepository.findById(id);
        } else {
            return Optional.empty();
        }
    }

    public Boolean isIdPresent(Long id) {
        return studentRepository.existsById(id);

    }

    public Student updateStudent(Long id, Student student) {
        Optional<Student> studentResp = studentRepository.findById(id);
        if (studentResp.isPresent()) {
            Student student1 = studentResp.get();
            if (student.getIs_deleted() != null ) {
                student1.setIs_deleted(student.getIs_deleted());
            }
            if (student.getAge() > 0) {
                student1.setAge(student.getAge());
            }
            if (student.getName() != null) {
                student1.setName(student.getName());
            }
            if (student.getEmail() != null) {
                student1.setEmail(student.getEmail());
            }
            if (student.getRollno() > 0) {
                student1.setRollno(student.getRollno());
            }


            return studentRepository.save(student1);
        }
//         jab return karna ho and hamara kaam already kahi
//         finish ho gya ho toh compiler ko assume karane ke liye exception throw karo
        throw new RuntimeException("STUDENT NOT FOUND");

    }

    public Student softDelete (Long id){
        if(studentRepository.existsById(id)){
            Optional<Student> s1 = getById(id);
            Student studentResp = s1.get();
            studentResp.setIs_deleted(true);
            studentRepository.save(studentResp);

               return studentResp;

        }
        else {
            return null;
        }
    }

    public List<Student> findAll(){
       return  studentRepository.findAll();

    }
}
