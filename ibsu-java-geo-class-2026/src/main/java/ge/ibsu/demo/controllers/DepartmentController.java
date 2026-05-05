package ge.ibsu.demo.controllers;

import ge.ibsu.demo.entities.Department;
import ge.ibsu.demo.entities.Employee;
import ge.ibsu.demo.services.DepartmentService;
import ge.ibsu.demo.services.EmployeeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import ge.ibsu.demo.dto.DepartmentAverageDto;
import ge.ibsu.demo.services.StudentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    private final EmployeeService employeeService;

    private final StudentService studentService;

    public DepartmentController(DepartmentService departmentService, EmployeeService employeeService, StudentService studentService) {
        this.departmentService = departmentService;
        this.employeeService = employeeService;
        this.studentService = studentService;
    }

    @GetMapping("/all")
    public List<Department> getAll() {
        return departmentService.getAll();
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) throws Exception {
        return departmentService.getById(id);
    }

    @GetMapping("/{id}/employees")
    public List<Employee> getEmployees(@PathVariable Long id) {
        return employeeService.getByDepartment(id);
    }

    /**
     * Q1 – GET /api/departments/high-gpa
     * Returns departments with average student GPA > 3.0, sorted descending.
     */
    @GetMapping("/high-gpa")
    public List<DepartmentAverageDto> getHighGpaDepartments() {
        return studentService.getDepartmentsWithHighGpa();
    }

}
