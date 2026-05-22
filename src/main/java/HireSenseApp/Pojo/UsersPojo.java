package HireSenseApp.Pojo;

import java.util.Date;

public class UsersPojo {
	private int id;
	private String userName;
	private String emailId;
	private String password;
	private String role;
	private String status;
	private Date createdAt;
	public UsersPojo(int id, String userName, String emailId, String password, String role, String status,
			Date createdAt) {
		this.id = id;
		this.userName = userName;
		this.emailId = emailId;
		this.password = password;
		this.role = role;
		this.status = status;
		this.createdAt = createdAt;
	}
	public UsersPojo() {
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Date getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}
	
	

}
