package HireSenseApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import HireSenseApp.Pojo.ResumeAnalysisLogsPojo;
import HireSenseApp.dbutil.DBConnections;

public class ResumeAnalysisDao {
	     public static List<ResumeAnalysisLogsPojo> getLogsByUser(int userId)throws Exception{
	    	 Connection conn=null;
	    	 PreparedStatement ps=null;
	    	 ResultSet rs=null;
	    	 try {
	    		 List<ResumeAnalysisLogsPojo> list=new ArrayList<>();
	    		 conn=DBConnections.getConnection();
	    		 String sql="SELECT * FROM  resume_analysis_logs WHERE user_id=? ORDER BY created_at DESC";
	    		 ps=conn.prepareStatement(sql);
	    		 ps.setInt(1, userId);
	    		 rs=ps.executeQuery();
	    		 while(rs.next())
	    		 {
	    			 ResumeAnalysisLogsPojo rsmp=new ResumeAnalysisLogsPojo();
	    			rsmp.setId(rs.getInt("id"));
	    			rsmp.setUserId(rs.getInt("user_id"));
	    			rsmp.setJsonData(rs.getString("result_json"));
	    			rsmp.setCreatedAt(rs.getDate("created_at"));
	    			list.add(rsmp);
	    		 }
	    		return list; 
	    	 }finally {
	    		 if(ps!=null)
	    			 ps.close();
	    		 if(rs!=null)
	    			 rs.close();
	    	 }
	     }
	     public static void saveLog(int userId,String resultJson)throws Exception{
	    	 Connection conn=null;
	    	 PreparedStatement ps=null;
	    	
	    	 try {
	    		 conn=DBConnections.getConnection();
	    		 String sql="insert into resume_analysis_logs(user_id,result_json) values(?,?) ";
	    		 ps=conn.prepareStatement(sql);
	    		 ps.setInt(1, userId);
	    		 ps.setString(2,resultJson);
	    		 ps.executeUpdate();
	    		
	    		
	    	 }finally {
	    		 if(ps!=null)
	    			 ps.close();
	    		 
	    	 }
	     }
	     
	}

