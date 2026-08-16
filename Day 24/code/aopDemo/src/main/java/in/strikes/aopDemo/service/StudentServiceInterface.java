package in.saurabh_yadav.aopDemo.service;

import in.saurabh_yadav.aopDemo.dto.Student;

public interface StudentServiceInterface {

    Student createStudent(Student student);

    String getStudent(String s);
}
