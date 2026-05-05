package ge.ibsu.demo.dto;

/**
 * Q3 – DTO Projection: active employees earning above 5000.
 * Fields use the real Employee entity columns:
 *   firstName + lastName (instead of a single "name" field),
 *   department.name      (joined from Department),
 *   salary.
 */
public class EmployeeReportDto {

    private String firstName;
    private String lastName;
    private String departmentName;
    private Double salary;

    // Constructor matched to JPQL "new" expression
    public EmployeeReportDto(String firstName, String lastName, String departmentName, Double salary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.departmentName = departmentName;
        this.salary = salary;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
}
