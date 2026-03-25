package tn.iteam.course.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.stereotype.Repository;
import tn.iteam.course.Course;

// Ova utiliser une classe DAO utilisant EntityManager de JPA
@Repository
@Transactional
public class CourseJpaRepository {
    @PersistenceContext // it is better than @Authowired
    private EntityManager entityManager;

    public void insert(Course course) {
        entityManager.merge(course);
    }
    public Course findById(Long id) {
        Course course = entityManager.find(Course.class, id);
        return  course;
    }

    public void deleteById(Long id) {
        Course course = entityManager.find(Course.class, id);
        entityManager.remove(course);
    }

}
