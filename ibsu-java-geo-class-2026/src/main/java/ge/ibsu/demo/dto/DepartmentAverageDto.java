package ge.ibsu.demo.dto;

/**
 * Q1 – DTO Projection: department name + average GPA
 * Used with JPQL constructor expression (new keyword).
 */
public class DepartmentAverageDto {

    private String departmentName;
    private Double averageGpa;

    // JPQL calls this constructor via "new ge.ibsu.demo.dto.DepartmentAverageDto(...)"
    public DepartmentAverageDto(String departmentName, Double averageGpa) {
        this.departmentName = departmentName;
        this.averageGpa = averageGpa;
    }

    public String getDepartmentName() { return departmentName; }
    public void setDepartmentName(String departmentName) { this.departmentName = departmentName; }

    public Double getAverageGpa() { return averageGpa; }
    public void setAverageGpa(Double averageGpa) { this.averageGpa = averageGpa; }
}
