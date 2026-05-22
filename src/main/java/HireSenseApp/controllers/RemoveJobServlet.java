package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.dao.JobsDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class RemoveJobServlet extends HttpServlet {
	
	private static final long serialVersionUID=1L;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("NO need of post method inside a RemoveJobservlet");
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"admin".equals((String)session.getAttribute("userRole"))) {
			resp.sendRedirect("login.jsp");
			return;
		}
		
		 try {
			 int jobId=Integer.parseInt(req.getParameter("jobId"));
			 boolean result=JobsDao.deleteJob(jobId);
			 if(result)
			 {
				 resp.sendRedirect("AdminDashboardServlet?success=1");
				 return ;
			 }
	}catch(Exception ex)
		 {
		ex.printStackTrace();
		resp.sendRedirect("AdminDashboardServlet?error=1");
		 }
	}
}
