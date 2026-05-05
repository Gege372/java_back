package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.DepartmentAverageDto;
import ge.ibsu.demo.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Q1 – Returns each department name and its average student GPA,
     * filtered to only departments where AVG(gpa) > 3.0,
     * sorted by average GPA descending.
     */
    @Query("""
        SELECT new ge.ibsu.demo.dto.DepartmentAverageDto(
            d.name,
            AVG(s.gpa)
        )
        FROM Student s
        JOIN s.department d
        GROUP BY d.name
        HAVING AVG(s.gpa) > 3.0
        ORDER BY AVG(s.gpa) DESC
    """)
    List<DepartmentAverageDto> findDepartmentsWithHighAverageGpa();
}
