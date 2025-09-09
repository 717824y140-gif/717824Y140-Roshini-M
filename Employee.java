package emp_performance_rev;
import java.util.List;
public class Employee {
	 private int empId;
	    private String name;
	    private String role;
	    private String dept;
	    private String reviewer;
	    public Employee(int empId, String name, String role, String dept, String reviewer) {
	        this.empId = empId;
	        this.name = name;
	        this.role = role;
	        this.dept = dept;
	        this.reviewer = reviewer;
	    }
	    public int getEmpId() { return empId; }
	    public void setEmpId(int empId) { this.empId = empId; }
	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }
	    public String getRole() { return role; }
	    public void setRole(String role) { this.role = role; }
	    public String getDept() { return dept; }
	    public void setDept(String dept) { this.dept = dept; }
	    public String getReviewer() { return reviewer; }
	    public void setReviewer(String reviewer) { this.reviewer = reviewer; }
}
