package emp_performance_rev;
import java.time.LocalDate;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Employee emp = new Employee(1, "Rose", "Developer", "IT", "Jack");
        Manager mgr = new Manager(2, "Jack", "Manager", "IT", "CEO");

        Objective obj1 = new Objective(101, "Improve Code Quality", "Enhance code quality through refactoring", 40, "In Progress");
        Objective obj2 = new Objective(102, "Increase Deployment Frequency", "Deploy updates more frequently", 60, "In Progress");

        KeyResult kr1 = new KeyResult(201, 101, "Code Review Score", 90, 85);
        KeyResult kr2 = new KeyResult(202, 102, "Deployments per Month", 5, 3);

        ReviewService reviewService = new ReviewService();
        reviewService.addObjective(obj1);
        reviewService.addObjective(obj2);
        reviewService.addKeyResult(kr1);
        reviewService.addKeyResult(kr2);

        reviewService.updateProgress(201, 90, false);
        reviewService.updateProgress(202, 4, false);

        double rating = reviewService.finalRating(emp);

        System.out.println("=== Employee Details ===");
        System.out.println("ID       : " + emp.getEmpId());
        System.out.println("Name     : " + emp.getName());
        System.out.println("Role     : " + emp.getRole());
        System.out.println("Dept     : " + emp.getDept());
        System.out.println("Reviewer : " + emp.getReviewer());

        System.out.println("\nEmployee Final Rating: " + rating);
    }
}
