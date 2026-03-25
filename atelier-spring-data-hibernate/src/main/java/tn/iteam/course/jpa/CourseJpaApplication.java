package tn.iteam.course.jdbc;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.iteam.course.Course;


public class CourseJpaApplication {

    // Injection par constructeur
    private final CourseJdbcRepository repository;

    public CourseJpaApplication(CourseJdbcRepository repository) {
        this.repository = repository;
    }


    public CommandLineRunner initData() {
        return args -> {
            Course course1 = new Course(1L, "Learn Spring Now JPA", "Walid Benna");
            Course course2 = new Course(2L, "Learn Spring Boot JPA", "Hassen Lazrag");
            Course course3 = new Course(3L, "Learn JDBC JPA", "Khayreddine Bacha");

            repository.insert(course1, course2, course3);
            repository.deleteById(3L);

            System.out.println(repository.findById(1L));
            System.out.println(repository.findById(2L));
        };
    }
}
