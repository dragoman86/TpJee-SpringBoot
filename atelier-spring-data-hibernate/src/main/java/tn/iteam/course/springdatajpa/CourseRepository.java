package tn.iteam.course.springdatajpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import tn.iteam.course.Course;

import java.util.List;

// POJO (Plain Old Java Object)
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    // Ajouter Une methode en utilisant JPAQL, HQL
    // select * from course where name like ?
    @Query("select c from Course c where c.name like %:x%")
    List<Course> search(@Param("x") String keyword);
    List<Course> findByNameContains(String name);
    List<Course> findByAuthorContains(String author);
}
