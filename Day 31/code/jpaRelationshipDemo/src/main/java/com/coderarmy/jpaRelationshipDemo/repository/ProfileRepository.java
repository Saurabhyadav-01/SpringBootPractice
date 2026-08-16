package com.saurabhyadav.jpaRelationshipDemo.repository;

import com.saurabhyadav.jpaRelationshipDemo.model.Profile;
import com.saurabhyadav.jpaRelationshipDemo.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class ProfileRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Profile profile) {
        entityManager.persist(profile);
    }
}
