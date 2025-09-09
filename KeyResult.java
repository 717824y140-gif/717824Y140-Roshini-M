package emp_performance_rev;

public class KeyResult {
	 private int krId;
	    private int objectiveId;
	    private String metric;
	    private double target;
	    private double progress;
	    public KeyResult(int krId, int objectiveId, String metric, double target, double progress) {
	        this.krId = krId;
	        this.objectiveId = objectiveId;
	        this.metric = metric;
	        this.target = target;
	        this.progress = progress;
	    }
	    public int getKrId() { return krId; }
	    public void setKrId(int krId) { this.krId = krId; }
	    public int getObjectiveId() { return objectiveId; }
	    public void setObjectiveId(int objectiveId) { this.objectiveId = objectiveId; }
	    public String getMetric() { return metric; }
	    public void setMetric(String metric) { this.metric = metric; }
	    public double getTarget() { return target; }
	    public void setTarget(double target) { this.target = target; }
	    public double getProgress() { return progress; }
	    public void setProgress(double progress) { this.progress = progress; }
	    public void updateProgress(double value) {
	        this.progress = value;
	    }
	    public void updateProgress(double value, boolean isPercentage) {
	        if (isPercentage) {
	            this.progress = (value / target) * 100;
	        } else {
	            this.progress = value;
	        }
	    }

}
