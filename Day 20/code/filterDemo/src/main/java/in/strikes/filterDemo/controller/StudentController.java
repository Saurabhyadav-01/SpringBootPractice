package in.saurabh_yadav.filterDemo.controller;

import in.saurabh_yadav.filterDemo.dto.Student;
import in.saurabh_yadav.filterDemo.dto.StudentResponseDto;
import in.saurabh_yadav.filterDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/students")
public class StudentController {

    StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> createStudent(@RequestBody Student student) {
        StudentResponseDto responseDto =
                studentService.createStudent(student);
        return ResponseEntity.ok(responseDto);
    }
}
