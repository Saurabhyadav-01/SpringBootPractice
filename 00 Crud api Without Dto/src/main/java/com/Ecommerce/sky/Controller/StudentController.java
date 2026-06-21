package com.Ecommerce.sky.Controller;


import com.Ecommerce.sky.Entity.Student;
import com.Ecommerce.sky.Service.StudentService;
import org.springframework.expression.spel.ast.BooleanLiteral;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/api/students")
public class StudentController {
    StudentService studentService;

    public StudentController (StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> create(@RequestBody Student student){
    Student studentresp = studentService.createStudent(student);

        return ResponseEntity.status(HttpStatus.CREATED).body(studentresp);
    }

    @DeleteMapping("/deleteById")
    public ResponseEntity<String> delete(@RequestParam Long id){
        Boolean isDeleted = studentService.deleteById(id);

        if(!isDeleted){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("DELETED SUCCESSFULLY");
    }

    @GetMapping("/findById")
    public ResponseEntity<Student> findByid(@RequestParam Long id) {
        Optional<Student> studentresp = studentService.getById(id);

        if (studentresp.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {

            Student Studentresp = studentresp.get();
            return ResponseEntity.ok(Studentresp);
        }
    }

    @PutMapping("/updateById")
    public ResponseEntity<Student> updateById(@RequestParam Long id, @RequestBody Student student){
        if(studentService.isIdPresent(id)){
            Student s1 = studentService.updateStudent(id, student);
            return ResponseEntity.ok(s1);
        }
        else {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/softDelete")
    public ResponseEntity<Student> softDelete(@RequestParam Long id){
        if(studentService.softDelete(id) == null) {
            return ResponseEntity.notFound().build();
        }
        else {
            return ResponseEntity.status(HttpStatus.OK).body(studentService.softDelete(id));
        }
    }


    @GetMapping
    public ResponseEntity<List<Student>> getAllstudents(){
        List<Student> studentList = studentService.findAll();


        return ResponseEntity.status(HttpStatus.FOUND).body(studentList);
    }
}
