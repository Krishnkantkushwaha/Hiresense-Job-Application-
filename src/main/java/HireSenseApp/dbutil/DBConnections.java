package HireSenseApp.dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnections {
	private static Connection conn;
//	this method is used to open a connection.
	public static void openConnection(String url,String userName,String password)
	{
		try {
			conn=DriverManager.getConnection(url,userName,password);
			System.out.println("Connection open SuccessFully!");
		}catch(SQLException ex)
		{
			System.out.println("Error to open Connection! "+ex.getMessage());
			ex.printStackTrace();
		}
	}	
	//this method is used to provided a connection objects.
	public static Connection getConnection()throws SQLException
	{
		if(conn==null)
		{
			throw new SQLException("Connecdtion is not opned!");
		}
		return conn;
	}
	
	//this method is close the connection.
	public static void closeConnection()
	{
		if(conn!=null) {
		try {
			conn.close();
			//System.out.println("Connection close Successfully!");
		}
		catch (SQLException ex) {
			System.out.println("Error to close Connection!"+ex.getMessage());
			ex.printStackTrace();
			}
		}
	}
}
