package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.dao.JobsDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ToggleJobStatusServlet  extends HttpServlet{
	private static final long serialVersionUID=1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"employer".equals(session.getAttribute("userRole"))) {
			resp.sendRedirect("JspFiles/login.jsp");
			return;
		}
		int jobId=Integer.parseInt(req.getParameter("jobId"));
		
		try {
			JobsDao.toggleJobStatus(jobId);
			resp.sendRedirect("EmployerDashboardServlet");			
			
		} catch (Exception e) {
			e.printStackTrace();
			resp.sendRedirect("EmployerDashboardServlet?error=1");
		}
	}

}
