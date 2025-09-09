package emp_performance_rev;
public class Manager extends Employee {
    public Manager(int empId, String name, String role, String dept, String reviewer) {
        super(empId, name, role, dept, reviewer);
    }
    @Override
    public String getReviewer() {
        return "Manager: " + super.getReviewer();
    }
}
