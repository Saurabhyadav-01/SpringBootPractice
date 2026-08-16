package com.saurabhyadav.jpaRelationshipDemo.service;

import com.saurabhyadav.jpaRelationshipDemo.model.Department;
import com.saurabhyadav.jpaRelationshipDemo.model.Student;
import com.saurabhyadav.jpaRelationshipDemo.repository.DepartmentRepository;
import com.saurabhyadav.jpaRelationshipDemo.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    StudentRepository studentRepository;

    DepartmentRepository departmentRepository;

    public StudentService(StudentRepository studentRepository,
                          DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }

    @Transactional
    public void createStudent(Student student, Long deptId) {
        Department department =
                departmentRepository.getDepartmentById(deptId);

        student.setDepartment(department);
        department.getStudents().add(student);

        studentRepository.save(student);
    }

    @Transactional
    public void createStudent(Student student, String deptName) {
       Department department = new Department();
       department.setName(deptName);

       student.setDepartment(department);
       department.getStudents().add(student);

       departmentRepository.save(department);
       studentRepository.save(student);
    }

}
