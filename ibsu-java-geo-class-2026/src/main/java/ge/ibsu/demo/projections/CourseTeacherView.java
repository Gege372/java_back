package ge.ibsu.demo.projections;

/**
 * Q2 – Interface Projection.
 * Spring Data generates a proxy at runtime.
 * The JPQL aliases must match the property name derived from each getter:
 *   getTitle()           → alias "title"
 *   getTeacherFullName() → alias "teacherFullName"
 */
public interface CourseTeacherView {

    String getTitle();

    String getTeacherFullName();
}
