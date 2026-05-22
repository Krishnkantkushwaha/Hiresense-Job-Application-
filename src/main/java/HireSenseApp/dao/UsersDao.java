package HireSenseApp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import HireSenseApp.Pojo.UsersPojo;
import HireSenseApp.dbutil.DBConnections;

public class UsersDao {
	
	//Register user method 
	public static int registerUsers(UsersPojo user)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		int count=0;
		try {
			conn=DBConnections.getConnection();
			//System.out.println("insert query is fire inside userDao class");
			ps=conn.prepareStatement("INSERT INTO users (user_name,email,password,role)values(?,?,?,?)");
			ps.setString(1, user.getUserName());
			ps.setString(2, user.getEmailId());
			ps.setString(3, user.getPassword());
			ps.setString(4, user.getRole());
			count=ps.executeUpdate();
			
		}finally {
			if(ps!=null)
				ps.close();
		}
		return count;
	}
	
	//Get user details by email id 
	public static UsersPojo getUserByEmail(String email)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rSet=null;
		UsersPojo user=null;
		try {
			conn=DBConnections.getConnection();
			//System.out.println("getUserbyEmail() inside userDao");
			ps=conn.prepareStatement("select * from users where email=?");
			ps.setString(1,email);
			rSet=ps.executeQuery();
			//System.out.println("execute query inside getuserbyEmail() in userDao");
			while(rSet.next())
			{
				user=new UsersPojo();
				user.setId(rSet.getInt("id"));
				user.setUserName(rSet.getString("user_name"));
				user.setEmailId(rSet.getString("email"));
				user.setPassword(rSet.getString("password"));
				user.setRole(rSet.getString("role"));
				user.setStatus(rSet.getString("status"));
				user.setCreatedAt(rSet.getDate("created_at"));				
			 }
			//System.out.println("execute afre while query inside getuserbyEmail() in userDao");

			return user;
			}finally {
			if(ps!=null)
				ps.close();
			if(rSet!=null)
				rSet.close();
		}
	}
	
	// get user by user id
	public static UsersPojo getUserById(int id)throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		ResultSet rSet=null;
		UsersPojo user=null;
		try {
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement("select * from users where id=?");
			ps.setInt(1,id);
			rSet=ps.executeQuery();
			while(rSet.next())
			{
				user=new UsersPojo();
				user.setId(rSet.getInt("id"));
				user.setUserName(rSet.getString("user_name"));
				user.setEmailId(rSet.getString("email"));
				user.setPassword(rSet.getString("password"));
				user.setRole(rSet.getString("role"));
				user.setStatus(rSet.getString("status"));
				user.setCreatedAt(rSet.getDate("created_at"));
			}
			return user;
			}finally {
			if(ps!=null)
				ps.close();
			if(rSet!=null)
				rSet.close();
		}

	}
	// get all users 
	public static List<UsersPojo> getAllUsers()throws Exception
	{
		Connection conn=null;
		Statement st=null;
		ResultSet rSet=null;
		List<UsersPojo> userList=new ArrayList<>();
		try {
			conn=DBConnections.getConnection();
			st=conn.createStatement();
			rSet=st.executeQuery("select * from users");
			while(rSet.next())
			{
				UsersPojo user=new UsersPojo();
				user.setId(rSet.getInt("id"));
				user.setUserName(rSet.getString("user_name"));
				user.setEmailId(rSet.getString("email"));
				user.setPassword(rSet.getString("password"));
				user.setRole(rSet.getString("role"));
				user.setStatus(rSet.getString("status"));
				user.setCreatedAt(rSet.getDate("created_at"));
				userList.add(user);
			}
			return userList;
			}finally {
			if(st!=null)
				st.close();
			if(rSet!=null)
				rSet.close();
		}
		
	}
	
	//update status by id method()
	public  static int updatestatus(int id,String status) throws Exception
	{
		Connection conn=null;
		PreparedStatement ps=null;
		int count=0;
		try {
			conn=DBConnections.getConnection();
			ps=conn.prepareStatement("Update users set status=? where id=?");
			
			ps.setString(1, status);
			ps.setInt(2, id);
			count=ps.executeUpdate();
		}finally {
			if(ps!=null)
				ps.close();
		}
		return count;
	}
	
	public static List<UsersPojo> getFilteredUsers(String search, String role, String status) {
        List<UsersPojo> users = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = DBConnections.getConnection(); // Replace with your connection method

            // Base query
            StringBuilder query = new StringBuilder("SELECT * FROM users WHERE role != 'admin'");

            // Dynamic filters
            if (search != null && !search.trim().isEmpty()) {
                query.append(" AND (user_name LIKE ? OR email LIKE ?)");
            }
            if (role != null && !role.trim().isEmpty() && !role.equalsIgnoreCase("all")) {
                query.append(" AND role = ?");
            }
            if (status != null && !status.trim().isEmpty() && !status.equalsIgnoreCase("all")) {
                query.append(" AND status = ?");
            }
            //System.out.println("line is getfilltered user()");

            query.append(" ORDER BY created_at DESC");

            ps = conn.prepareStatement(query.toString());

            // Set dynamic parameters
            int index = 1;
            if (search != null && !search.trim().isEmpty()) {
                ps.setString(index++, "%" + search.trim() + "%");
                ps.setString(index++, "%" + search.trim() + "%");
            }
            if (role != null && !role.trim().isEmpty() && !role.equalsIgnoreCase("all")) {
                ps.setString(index++, role);
            }
            if (status != null && !status.trim().isEmpty() && !status.equalsIgnoreCase("all")) {
                ps.setString(index++, status);
            }

            rs = ps.executeQuery();

            while (rs.next()) {
            	UsersPojo user=new UsersPojo();
				user.setId(rs.getInt("id"));
				user.setUserName(rs.getString("user_name"));
				user.setEmailId(rs.getString("email"));
				user.setPassword(rs.getString("password"));
				user.setRole(rs.getString("role"));
				user.setStatus(rs.getString("status"));
				user.setCreatedAt(rs.getDate("created_at"));				
                users.add(user);
            }
            

        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return users;
    }
	
}
