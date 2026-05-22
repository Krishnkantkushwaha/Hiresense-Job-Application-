package HireSenseApp.Pojo;

import java.sql.Date;

public class ApplicationsPojo {
	private int id;
	private int userId;
	private int jobId;
	private String resumePath;
	private double scroe;
	private String status;
	private Date appliedAt;
	
	
	public ApplicationsPojo() {
		
	}
	public ApplicationsPojo(int id, int userId, int jobId, String resumePath, double scroe, String status,
			Date appliedAt) {
		
		this.id = id;
		this.userId = userId;
		this.jobId = jobId;
		this.resumePath = resumePath;
		this.scroe = scroe;
		this.status = status;
		this.appliedAt = appliedAt;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getJobId() {
		return jobId;
	}
	public void setJobId(int jobId) {
		this.jobId = jobId;
	}
	public String getResumePath() {
		return resumePath;
	}
	public void setResumePath(String resumePath) {
		this.resumePath = resumePath;
	}
	public double getScroe() {
		return scroe;
	}
	public void setScroe(double scroe) {
		this.scroe = scroe;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getAppliedAt() {
		return appliedAt;
	}
	public void setAppliedAt(Date appliedAt) {
		this.appliedAt = appliedAt;
	}
	
	

}
