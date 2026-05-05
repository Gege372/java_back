package ge.ibsu.demo.controllers;

import ge.ibsu.demo.projections.CourseTeacherView;
import ge.ibsu.demo.repositories.CourseRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Q2 – REST controller exposing the CourseTeacherView interface projection.
 */
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseRepository courseRepository;

    public CourseController(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /**
     * GET /api/courses/with-teacher
     * Returns every course title together with the teacher's full name,
     * using an interface projection populated via a JPQL JOIN.
     */
    @GetMapping("/with-teacher")
    public List<CourseTeacherView> getCoursesWithTeacher() {
        return courseRepository.findAllCourseTeacherViews();
    }
}
