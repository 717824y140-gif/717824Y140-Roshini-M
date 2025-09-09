package emp_performance_rev;
import java.util.ArrayList;
import java.util.List;
public class ReviewService {
	   private List<Objective> objectives = new ArrayList<>();
	    private List<KeyResult> keyResults = new ArrayList<>();
	    public void addObjective(Objective objective) {
	        objectives.add(objective);
	    }

	    public void addKeyResult(KeyResult keyResult) {
	        keyResults.add(keyResult);
	    }
	    public void updateProgress(int krId, double value, boolean isPercentage) {
	        for (KeyResult kr : keyResults) {
	            if (kr.getKrId() == krId) {
	                kr.updateProgress(value, isPercentage);
	                break;
	            }
	        }
	    }
	    public double finalRating(Employee employee) {
	        double totalRating = 0;
	        for (Objective obj : objectives) {
	            double objRating = 0;
	            for (KeyResult kr : keyResults) {
	                if (kr.getObjectiveId() == obj.getObjId()) {
	                    objRating += (kr.getProgress() / kr.getTarget()) * obj.getWeightage();
	                }
	            }
	            totalRating += objRating;
	        }
	        return totalRating;
	    }

}
