package HireSenseApp.Pojo;

import java.util.Date;

public class JobsPojo {
	private int id;
	private String title;
	private String descriptions;
	private String skills;
	private String company;
	private String location;
	private String experience;
	private String packageLPA;
	private int vacancies;
	private int employerId;
	private Date createAt;
	private String status;
	private int applicationCount;
	private double score;
	
	public JobsPojo(int id, String title, String descriptions, String skills, String company, String location,
			String experience, String packageLPA, int vacancies, int employerId, Date createAt, String status,
			int applicationCount, double score) {
		this.id = id;
		this.title = title;
		this.descriptions = descriptions;
		this.skills = skills;
		this.company = company;
		this.location = location;
		this.experience = experience;
		this.packageLPA = packageLPA;
		this.vacancies = vacancies;
		this.employerId = employerId;
		this.createAt = createAt;
		this.status = status;
		this.applicationCount = applicationCount;
		this.score = score;
	}
	
	public JobsPojo() {
		
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescriptions() {
		return descriptions;
	}
	public void setDescriptions(String descriptions) {
		this.descriptions = descriptions;
	}
	public String getSkills() {
		return skills;
	}
	public void setSkills(String skills) {
		this.skills = skills;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getExperience() {
		return experience;
	}
	public void setExperience(String experience) {
		this.experience = experience;
	}
	public String getPackageLPA() {
		return packageLPA;
	}
	public void setPackageLPA(String packageLPA) {
		this.packageLPA = packageLPA;
	}
	public int getVacancies() {
		return vacancies;
	}
	public void setVacancies(int vacancies) {
		this.vacancies = vacancies;
	}
	public int getEmployerId() {
		return employerId;
	}
	public void setEmployerId(int employerId) {
		this.employerId = employerId;
	}
	public Date getCreateAt() {
		return createAt;
	}
	public void setCreateAt(Date createAt) {
		this.createAt = createAt;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getApplicationCount() {
		return applicationCount;
	}
	public void setApplicationCount(int applicationCount) {
		this.applicationCount = applicationCount;
	}
	public double getScore() {
		return score;
	}
	public void setScore(double score) {
		this.score = score;
	}
	

}
