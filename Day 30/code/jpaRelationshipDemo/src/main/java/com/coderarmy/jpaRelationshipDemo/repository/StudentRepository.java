package com.saurabhyadav.jpaRelationshipDemo.repository;

import com.saurabhyadav.jpaRelationshipDemo.model.Department;
import com.saurabhyadav.jpaRelationshipDemo.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;


@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Student student) {
        entityManager.persist(student);
    }
}
