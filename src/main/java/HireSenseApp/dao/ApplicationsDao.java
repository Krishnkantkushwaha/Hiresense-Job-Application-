package HireSenseApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import HireSenseApp.Pojo.ApplicationsPojo;
import HireSenseApp.dbutil.DBConnections;

public class ApplicationsDao {
	
	public static boolean apply(ApplicationsPojo app)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		
		try
		{
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement("insert into applications (user_id,job_id,resume_path,score) values(?,?,?,?)");
			ps.setInt(1, app.getUserId());
			ps.setInt(2, app.getJobId());
			ps.setString(3, app.getResumePath());
			ps.setDouble(4, app.getScroe());
			int res=ps.executeUpdate();
			return res>0;
		}finally {
			if(ps!=null)
				ps.close();
		}
	}
	
	//method to get all applictions 
	public static List<ApplicationsPojo> getApplicationsByUser(int userId)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		List<ApplicationsPojo>applist=new ArrayList<>();
		try {
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement("select * from applications where user_id=?");
			ps.setInt(1, userId);
			rs=ps.executeQuery();
			while(rs.next())
			{
				ApplicationsPojo app=new ApplicationsPojo();
				app.setId(rs.getInt("id"));
				app.setUserId(rs.getInt("user_id"));
				app.setJobId(rs.getInt("job_id"));
				app.setResumePath(rs.getString("resume_path"));
				app.setScroe(rs.getDouble("score"));
				app.setStatus(rs.getString("status"));
				app.setAppliedAt(rs.getDate("applied_at"));
				applist.add(app);				
			}
			return applist;
		}finally {
			if(rs!=null)
				rs.close();
			if(ps!=null)
				ps.close();
		}
	}
	
	public static List<ApplicationsPojo> getApplicationByJobAndStatus(int jobId,String status)throws SQLException
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		try {
			List<ApplicationsPojo> list=new ArrayList<>();
			String sql="SELECT * FROM applications WHERE job_id=? AND status=? ORDER BY score DESC";
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement(sql);
			ps.setInt(1, jobId);
			ps.setString(2, status);
			rs=ps.executeQuery();
			while(rs.next())
			{
				ApplicationsPojo applications=new ApplicationsPojo(rs.getInt("id"),rs.getInt("user_id"),rs.getInt("job_id"),rs.getString("resume_path"),rs.getFloat("score"),rs.getString("status"),rs.getDate("applied_at"));
				list.add(applications);
			}
			return list;
			
		}finally {
			
			if(rs!=null)
				rs.close();
			if(ps!=null)
				ps.close();
			
		}
	}
	
	public static boolean updateApplicationStatus(int appId,String status)throws SQLException
	{
		Connection conn=null;
		PreparedStatement ps=null;
		try {
			conn=DBConnections.getConnection();
			String sql="UPDATE applications SET status=? WHERE id=?";
			ps=conn.prepareStatement(sql);
			ps.setString(1, status);
			ps.setInt(2, appId);
			int res=ps.executeUpdate();
			return res>0;
		}finally {
			if(ps!=null)
				ps.close();
		}
	}
}
