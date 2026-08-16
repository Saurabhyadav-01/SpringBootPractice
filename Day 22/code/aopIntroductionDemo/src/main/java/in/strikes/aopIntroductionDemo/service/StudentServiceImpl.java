package in.saurabh_yadav.aopIntroductionDemo.service;

import in.saurabh_yadav.aopIntroductionDemo.dto.Student;
import in.saurabh_yadav.aopIntroductionDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    private StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void createStudent(Student student) {
//        try {
//            Thread.sleep(2000);
//        }
//        catch(Exception e) {}

        studentRepository.save(student);
    }
}
