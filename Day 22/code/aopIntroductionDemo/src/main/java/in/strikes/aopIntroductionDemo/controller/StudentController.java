package in.saurabh_yadav.aopIntroductionDemo.controller;

import in.saurabh_yadav.aopIntroductionDemo.dto.Student;
import in.saurabh_yadav.aopIntroductionDemo.service.StudentService;
import in.saurabh_yadav.aopIntroductionDemo.service.StudentServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(Student student) {
        studentService.createStudent(student);
        return ResponseEntity.ok("DONE");
    }
}
