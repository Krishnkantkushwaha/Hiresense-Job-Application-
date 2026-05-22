package HireSenseApp.Pojo;

import java.sql.Date;

public class ResumeAnalysisLogsPojo {
	private int id;
	private int userId;
	private String jsonData;
	private Date createdAt;
	
	
	public ResumeAnalysisLogsPojo() {
		
	}
	public ResumeAnalysisLogsPojo(int id, int userId, String jsonData, Date createdAt) {
		
		this.id = id;
		this.userId = userId;
		this.jsonData = jsonData;
		this.createdAt = createdAt;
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
	public String getJsonData() {
		return jsonData;
	}
	public void setJsonData(String jsonData) {
		this.jsonData = jsonData;
	}
	public Date getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
	
	

}
