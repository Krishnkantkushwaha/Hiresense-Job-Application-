package HireSenseApp.controllers;

import java.io.IOException;
import java.util.List;

import HireSenseApp.Pojo.ApplicationsPojo;
import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.dao.ApplicationsDao;
import HireSenseApp.dao.JobsDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ViewApplicationServlet extends HttpServlet{
	private static final long serialVersionUID=1L;
	
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	HttpSession session=req.getSession(false);
	if(session==null || session.getAttribute("userId")==null || !"employer".equals(session.getAttribute("userRole"))) {
		resp.sendRedirect("JspFiles/login.jsp");
		return;
	}
	try {
		//System.out.println("28 status is : "+req.getParameter("status"));
		int jobId=Integer.parseInt(req.getParameter("jobId"));
		//System.out.println(" 30 job id is: "+jobId);
		String status =req.getParameter("status")!=null?req.getParameter("status"):"applied";
		
		JobsPojo job=JobsDao.getJobById(jobId);
		
	if(job==null)
	{
		resp.sendRedirect("EmployerDashboardServlet?error=InvalidJob");
		return;
	}
	List<ApplicationsPojo> appList=ApplicationsDao.getApplicationByJobAndStatus(jobId, status);	
	//System.out.println("jobId si :"+jobId+" and status si:"+ status);
	
	req.setAttribute("job",job);
	req.setAttribute("applicants", appList);
	req.setAttribute("status", status);
	RequestDispatcher rd=req.getRequestDispatcher("JspFiles/viewApplicants.jsp");
    rd.forward(req, resp);
	
	}catch(Exception ex)
	{
		ex.printStackTrace();
		throw new ServletException("Unable to fetch application or job details!");
	}
}
}
