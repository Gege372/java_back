package ge.ibsu.demo.services;

import ge.ibsu.demo.dto.DepartmentAverageDto;
import ge.ibsu.demo.repositories.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Q1 – Service layer for Student/Department aggregation queries.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Returns departments whose average student GPA exceeds 3.0,
     * sorted by average GPA descending.
     */
    public List<DepartmentAverageDto> getDepartmentsWithHighGpa() {
        return studentRepository.findDepartmentsWithHighAverageGpa();
    }
}
