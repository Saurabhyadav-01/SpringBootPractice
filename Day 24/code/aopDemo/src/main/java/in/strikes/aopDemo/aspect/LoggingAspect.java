package in.saurabh_yadav.aopDemo.aspect;

import in.saurabh_yadav.aopDemo.dto.Student;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

//    @Pointcut("within(in.saurabh_yadav.aopDemo.service..*) " +
//            "&&" +
//            "execution(public * * (..))")
//    public void logPublicServiceMethod() {
//        // empty body
//    }

//    @Before("@within(org.springframework.stereotype.Service)")
//    public void logBeforeMethod() {
//        System.out.println("Method Intercepted");
//    }

//    @Before("args(in.saurabh_yadav.aopDemo.dto.Student) " +
//            "&&" +
//            "within(in.saurabh_yadav.aopDemo.service..*)")
//    public void logBeforeMethod2() {
//        System.out.println("Method Intercepted");
//    }

//    @Before("@args(jdk.jfr.Timestamp) " +
//            "&&" +
//            "within(in.saurabh_yadav.aopDemo.service..*)")
//    public void logBeforeMethod3() {
//        System.out.println("Method Intercepted");
//    }

    @Before("this(in.saurabh_yadav.aopDemo.service.StudentService)")
    public void logBeforeMethod4() {
        System.out.println("Method Intercepted");
    }

//    @Before("execution(in.saurabh_yadav.aopDemo.dto.Student " +
//            "in.saurabh_yadav.aopDemo.service.StudentService.createStudent(" +
//            "in.saurabh_yadav.aopDemo.dto.Student))")
//    public void logBeforeMethod2() {
//        System.out.println("Method Intercepted");
//    }
}









