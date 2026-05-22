package HireSenseApp.controllers;

import java.io.IOException;
import java.util.List;

import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.Pojo.UsersPojo;
import HireSenseApp.dao.JobsDao;
import HireSenseApp.dao.UsersDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AdminDashboardServlet extends HttpServlet{
	private static final long serialVersionUID=1L;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"admin".equals(session.getAttribute("userRole")))
		{
			resp.sendRedirect("JspFiles/login.jsp");
			return ;
		}
		
		String search=req.getParameter("search");
		String role=req.getParameter("role");
		String status=req.getParameter("status");
		
		try {
			List<UsersPojo> users=UsersDao.getFilteredUsers(search, role, status);
			List<JobsPojo> job=JobsDao.getAllJobsWithEmployeAndApplicantCount();
			req.setAttribute("users", users);
			req.setAttribute("job", job);
			req.getRequestDispatcher("JspFiles/adminPanel.jsp").forward(req, resp);
			
		}catch (Exception ex) {
			ex.printStackTrace();
			resp.sendRedirect("Unable to fetch user data and jobs inside the Admindashboard servlet! ");
		}
	}	

}
