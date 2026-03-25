package tn.iteam.course.jdbc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import tn.iteam.course.Course;

// Classe DAO(Data Access Object) : c'est la classe responsable
// Communiquer avec la base
@Repository // @Component
public class CourseJdbcRepository {

    @Autowired // Injection sur le champ
    private JdbcTemplate jdbcTemplate;

    private static String INSERT_QUERY_ANCIEN=
            """
                    insert into course(id, name, author)
                     values(1, 'Learn Spring Data', 'Walid Banna' );
                    """;
    private static String INSERT_QUERY=
            """
                    insert into course(id, name, author)
                     values(?,?,?);
                    """;

    private static String DELETE_QUERY=
            """
                    delete from course where id = ?;
                    """;

    private static String SELECT_QUERY=
            """
                    select * from course where id =?;
                    """;


    public void insert(Course course) {
        jdbcTemplate.update(INSERT_QUERY,
                course.getId(),
                course.getName(),
                course.getAuthor());
    }

    public void insert(Course course1, Course course2, Course course3) {
        insert(course1);
        insert(course2);
        insert(course3);
    }

    public void deleteById(Long id) {
        jdbcTemplate.update(DELETE_QUERY,id);
    }

    public Course findById(Long id) {
        // ResultSet ----> Java Bean (en utilisant Mapper)
        Course course = jdbcTemplate.queryForObject(SELECT_QUERY,
                new BeanPropertyRowMapper<>(Course.class), id);

        return course;
    }
}
 