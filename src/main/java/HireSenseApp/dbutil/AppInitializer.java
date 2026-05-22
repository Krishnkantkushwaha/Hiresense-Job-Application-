package HireSenseApp.dbutil;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class AppInitializer implements ServletContextListener{
	public void contextInitialized(ServletContextEvent sce)
	{
	ServletContext ctxt=sce.getServletContext();
	String dburl=ctxt.getInitParameter("dburl");
	String username=ctxt.getInitParameter("username");
	String password=ctxt.getInitParameter("password");
	DBConnections.openConnection(dburl, username, password);
	String appname=ctxt.getInitParameter("appname");
	ctxt.setAttribute("appName", appname);
	}
	
	public void contextDesrtroyed(ServletContextEvent ev)
	{
		DBConnections.closeConnection();
	}
	// crtl + shift +O to import package

}
