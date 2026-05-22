package HireSenseApp.controllers;

import java.io.IOException;
import java.util.List;

import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.dao.JobsDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class EmployerDashboardServlet extends HttpServlet{
	private static final long serialVersionUID=1L;
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	HttpSession session=req.getSession(false);
	if(session==null || session.getAttribute("userId")==null || !"employer".equals(session.getAttribute("userRole"))) {
		resp.sendRedirect("JspFiles/login.jsp");
		return;
	}
	int employerId=(Integer)session.getAttribute("userId");
	String search=req.getParameter("search");
	String status=req.getParameter("status");
	String sort=req.getParameter("sort");
	try {
		List<JobsPojo> jobList=JobsDao.getJobsByEmployer(employerId, search, status, sort);
		req.setAttribute("jobList", jobList);
		req.setAttribute("search", search);
		req.setAttribute("status", status);
		req.setAttribute("sort", sort);
		RequestDispatcher rd=req.getRequestDispatcher("JspFiles/employerDashboard.jsp");
		rd.forward(req, resp);
		
		
	} catch (Exception ex) {
		ex.printStackTrace();
		resp.sendRedirect("Unable to fetch the data  by jobs ");
	}
}

@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("EmployerDashboardServlet post method not need");
	}

}
