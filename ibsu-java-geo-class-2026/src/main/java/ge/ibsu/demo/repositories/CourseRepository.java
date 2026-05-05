package ge.ibsu.demo.repositories;

import ge.ibsu.demo.entities.Course;
import ge.ibsu.demo.projections.CourseTeacherView;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /**
     * Q2 – JOIN query returning an interface projection.
     * Aliases must exactly match the getter names in CourseTeacherView
     * (Spring strips "get" and lowercases the first letter):
     *   getTitle()           → AS title
     *   getTeacherFullName() → AS teacherFullName
     */
    @Query("""
        SELECT c.title       AS title,
               t.fullName    AS teacherFullName
        FROM Course c
        JOIN c.teacher t
    """)
    List<CourseTeacherView> findAllCourseTeacherViews();
}
