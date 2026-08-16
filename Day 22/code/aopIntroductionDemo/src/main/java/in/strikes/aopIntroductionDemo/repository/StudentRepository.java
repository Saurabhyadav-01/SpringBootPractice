package in.saurabh_yadav.aopIntroductionDemo.repository;

import in.saurabh_yadav.aopIntroductionDemo.dto.Student;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    public void save(Student student) {
        System.out.println("Student saved");

    }
}
