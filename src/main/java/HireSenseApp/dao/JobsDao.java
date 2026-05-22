package HireSenseApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.dbutil.DBConnections;

public class JobsDao {
	
	//post jobs is present or not
	public static boolean postJob(JobsPojo jobs)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		
		try {
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement("Insert into Jobs(title,descriptions,skills,company,location,experience,package_lpa,vacancies,employer_id)values(?,?,?,?,?,?,?,?,?)");
			ps.setString(1, jobs.getTitle());
			ps.setString(2, jobs.getDescriptions());
			ps.setString(3, jobs.getSkills());
			ps.setString(4, jobs.getCompany());
			ps.setString(5, jobs.getLocation());
			ps.setString(6, jobs.getExperience());
			ps.setString(7, jobs.getPackageLPA());
			ps.setInt(8, jobs.getVacancies());
			ps.setInt(9, jobs.getEmployerId());
			return ps.executeUpdate()==1;
			
	}finally {
		if(ps!=null)
			ps.close();
		}
		
	}
	
	// get job by id 
	public static JobsPojo getJobById(int id)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		JobsPojo job=null;
		try {
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement("select * from jobs where id=?");
			ps.setInt(1, id);
			rs=ps.executeQuery();
			while(rs.next())
			{
				job=new JobsPojo();
				job.setId(id);
				job.setTitle(rs.getString("title"));
				job.setDescriptions(rs.getString("descriptions"));
				job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLPA(rs.getString("package_lpa"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreateAt(rs.getDate("created_at"));
				job.setStatus(rs.getString("status"));
			}
		}finally {
			if(ps!=null)
				ps.close();
			if(rs!=null)
				rs.close();
		}
		return job;
	}
	
	//  
	public static List<JobsPojo> getJobsByEmployer(int employerId, String search, String status, String sort) throws Exception 
	{
			  Connection conn = null;
			  PreparedStatement ps = null;
			  ResultSet rs = null;
			  List<JobsPojo> list = new ArrayList<>();
			  
			  try {
			  // Create a list to hold the resulting JobPojo objects
			  
			  
			  // Get a connection to the database
			  conn = DBConnections.getConnection();
			  
			  // Base SQL query to fetch job details along with the count of applicants
			  StringBuilder sql = new StringBuilder(
			  "SELECT j.*, (SELECT COUNT(*) FROM applications a WHERE a.job_id = j.id) AS applicant_count "
			  + "FROM jobs j WHERE j.employer_id = ?");
			  
			  // Prepare list of parameters for the query
			  List<Object> params = new ArrayList<>();
			  params.add(employerId); // First parameter is always employerId
			  
			  // Add search condition if the search term is provided
			  if (search != null && !search.trim().isEmpty()) {
			  sql.append(" AND j.title LIKE ?");
			  params.add("%" + search + "%");
			  }
			  
			  // Add job status filter if provided
			  if (status != null && !status.trim().isEmpty()) {
			  sql.append(" AND j.status = ?");
			  params.add(status);
			  }
			  
			  // Handle sorting based on applicant count or created_at
			  if ("asc".equalsIgnoreCase(sort)) {
			  sql.append(" ORDER BY applicant_count ASC");
			  } else if ("desc".equalsIgnoreCase(sort)) {
			  sql.append(" ORDER BY applicant_count DESC");
			  } else {
			  sql.append(" ORDER BY j.created_at DESC");
			  }
			  
			  // Prepare and bind parameters to the SQL statement
			  ps = conn.prepareStatement(sql.toString());
			  for (int i = 0; i < params.size(); i++) {
			  ps.setObject(i + 1, params.get(i));
			  }
			  
			  // Execute the query and process the result set
			  rs = ps.executeQuery();
			  while (rs.next()) {
			  // Populate the JobPojo object with data from result set
			  JobsPojo job = new JobsPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				job.setDescriptions(rs.getString("descriptions"));
				job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLPA(rs.getString("package_lpa"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreateAt(rs.getDate("created_at"));
				job.setStatus(rs.getString("status"));
				job.setApplicationCount(rs.getInt("applicant_count"));
				list.add(job); 
				// Add job to the list
			  }
			  
			  // Return the final list of jobs
			  
			  } finally {
			  // Clean up resources to avoid memory leaks
			  if(rs!=null)
			       rs.close();
			  if(ps!=null)
			       ps.close();
			  }
			  return list;
		}
	
	//  toggle job status active replace inactive and inactive to replace active
	public static void toggleJobStatus(int jobid)throws SQLException
	{
		Connection conn = null;
		  PreparedStatement ps = null;
		  try {
			  conn=DBConnections.getConnection();
			  ps=conn.prepareStatement("UPDATE jobs SET status=CASE WHEN status ='active' THEN 'inactive'ELSE 'active' END WHERE id=?");
			  ps.setInt(1, jobid);
			  ps.executeUpdate();
			  
		  }finally {
			  if(ps!=null)
			       ps.close();
		  }
	}
	
	// delete jobs in the database
	public static boolean deleteJob(int jobid)throws Exception
	{
		Connection conn = null;
		PreparedStatement ps1 = null,ps2=null;
		int rowsEffected=0;
		try {
			conn=DBConnections.getConnection();
			conn.setAutoCommit(false);
			  ps1=conn.prepareStatement("Delete from applications where job_id=?");
			  ps1.setInt(1, jobid);
			  ps1.executeUpdate();
			  ps2=conn.prepareStatement("Delete from jobs where id=?");
			  ps2.setInt(1, jobid);
			  rowsEffected=ps2.executeUpdate();
			  conn.commit();
		}catch (Exception ex) {
			if(conn!=null)
				conn.rollback();
			throw ex;
		}
		finally {
			if(ps1!=null)
				ps1.close();
			if(ps2!=null)
				ps2.close();
		}
		return rowsEffected>0;		
	}
	
	//get all jobs from user DashBoard
	public static List<JobsPojo> getAllJobsForUserDashboard(String search,String sort,String location,String experience ,String packageLpa )throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		List<JobsPojo> list=new ArrayList<>();
		try {
			conn=DBConnections.getConnection();
			
			StringBuilder sql = new StringBuilder(
				     "SELECT j.*, "
				    	+ "(SELECT COUNT(*) FROM applications a WHERE a.job_id = j.id) AS applicant_count "
				       + "FROM jobs j WHERE j.status = 'active'");

				   List<Object> params = new ArrayList<>();

				   // Step 3: Add optional filters based on provided parameters

				   if (search != null && !search.trim().isEmpty()) {
				    sql.append(" AND (j.title LIKE ? OR j.company LIKE ?)");
				    String keyword = "%" + search.trim() + "%";
				    params.add(keyword);
				    params.add(keyword);
				   }

				   if (location != null && !location.trim().isEmpty()) {
				    sql.append(" AND j.location LIKE ?");
				    params.add("%" + location.trim() + "%");
				   }

				   if (experience != null && !experience.trim().isEmpty()) {
				    sql.append(" AND j.experience = ?");
				    params.add(experience.trim());
				   }

				   if (packageLpa != null && !packageLpa.trim().isEmpty()) {
				    sql.append(" AND j.package_lpa = ?");
				    params.add(packageLpa.trim());
				   }

				   // Step 4: Add sorting logic
				   if ("asc".equalsIgnoreCase(sort)) {
				    sql.append(" ORDER BY j.vacancies ASC");
				   } else if ("desc".equalsIgnoreCase(sort)) {
				    sql.append(" ORDER BY j.vacancies DESC");
				   } else {
				    sql.append(" ORDER BY j.created_at DESC"); // Default: latest first
				   }

				   // Step 5: Prepare and execute SQL statement
				   ps = conn.prepareStatement(sql.toString());
				   for (int i = 0; i < params.size(); i++) {
				    ps.setObject(i + 1, params.get(i));
				   }

				   rs = ps.executeQuery();
			//System.out.println("error come in after getAllJobsForUserDashboard() in jobsDao");
			
			while(rs.next())
			{
				//populate the jobPOjo object with data from the result;
				JobsPojo job=new JobsPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				job.setDescriptions(rs.getString("descriptions"));
				job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLPA(rs.getString("package_lpa"));
				job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreateAt(rs.getDate("created_at"));
				job.setStatus(rs.getString("status"));
				job.setApplicationCount(rs.getInt("applicant_count"));
				list.add(job); 
			}
		}finally {
		if(ps!=null)
			ps.close();
		if(rs!=null)
			rs.close();
	}
		return list;
	}
	
	// get all job with application count 
	public static List<JobsPojo> getAllJobsWithEmployeAndApplicantCount()throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		List<JobsPojo> joblist=new ArrayList<>();
		try {
			conn=DBConnections.getConnection();
			String query=new String("SELECT j.*,(SELECT COUNT(*) FROM applications a WHERE a.job_id=j.id)as applicant_count FROM jobs j");
			ps=conn.prepareStatement(query);
			rs=ps.executeQuery();
			while(rs.next())
			{
				JobsPojo job=new JobsPojo();
				job.setId(rs.getInt("id"));
				job.setTitle(rs.getString("title"));
				//job.setDescriptions(rs.getString("descriptions"));
				//job.setSkills(rs.getString("skills"));
				job.setCompany(rs.getString("company"));
				job.setLocation(rs.getString("location"));
				job.setExperience(rs.getString("experience"));
				job.setPackageLPA(rs.getString("package_lpa"));
				//job.setVacancies(rs.getInt("vacancies"));
				job.setEmployerId(rs.getInt("employer_id"));
				job.setCreateAt(rs.getDate("created_at"));
				job.setStatus(rs.getString("status"));
				job.setApplicationCount(rs.getInt("applicant_count"));
				joblist.add(job); 
			}
			return joblist;
		}finally {
			if(ps!=null)
				ps.close();
			if(rs!=null)
				rs.close();
		}		
	}
	
	// get all application by jobId and status
	public static void getApplicationByJobId()throws Exception
	{
		
	}
	
	//update application
	public static void update() {
		
	}

}
