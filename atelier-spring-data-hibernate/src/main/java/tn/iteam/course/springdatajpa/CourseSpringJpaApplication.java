package tn.iteam.course.springdatajpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.iteam.course.Course;
import tn.iteam.course.jpa.CourseJpaRepository;

import java.util.List;

@Configuration
public class CourseSpringJpaApplication {
    // C'est une injection par constructeur
    private final CourseRepository repository;

    public CourseSpringJpaApplication(CourseRepository repository) {
        this.repository = repository;
    }

    @Bean
    public CommandLineRunner initData(){
        return args -> {
            Course course1 = new Course(null, "Learn Spring Data JPA", "Hassen Lazrag");
            repository.save(course1);
            Course course2 = new Course(null, "Learn Angular Data JPA", "Walid Banna");
            repository.save(course2);
            Course course3 = new Course(null, "Devops Data JPA", "Trabelssi KH");
            repository.save(course3);
            //repository.deleteById(3L);

            List<Course> courses = repository.findByNameContains("JPA");
            courses.forEach(System.out::println);
        };
    }
}
