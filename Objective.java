package emp_performance_rev;

public class Objective {
	 private int objId;
	    private String title;
	    private String description;
	    private double weightage;
	    private String status;
	    public Objective(int objId, String title, String description, double weightage, String status) {
	        this.objId = objId;
	        this.title = title;
	        this.description = description;
	        this.weightage = weightage;
	        this.status = status;
	    }
	    public int getObjId() { return objId; }
	    public void setObjId(int objId) { this.objId = objId; }
	    public String getTitle() { return title; }
	    public void setTitle(String title) { this.title = title; }
	    public String getDescription() { return description; }
	    public void setDescription(String description) { this.description = description; }
	    public double getWeightage() { return weightage; }
	    public void setWeightage(double weightage) { this.weightage = weightage; }
	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }
}
