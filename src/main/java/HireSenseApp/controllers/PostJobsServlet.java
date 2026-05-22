package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.dao.JobsDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class PostJobsServlet  extends HttpServlet{
private static final long serialVersionUID=1L;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//System.out.println("post job servlet started");
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"employer".equals(session.getAttribute("userRole"))) {
			resp.sendRedirect("JspFiles/login.jsp");
			return;
		}
		//System.out.println("employer id is "+session.getAttribute("userId"));
		try {
			int employerId=(Integer)session.getAttribute("userId");
			String title=req.getParameter("job_title");
			String description=req.getParameter("description");
			String skills=req.getParameter("required_skills");
			String company=req.getParameter("company");
			String location=req.getParameter("location");
			String experience=req.getParameter("experience");
			String packgeLPA=req.getParameter("packagelpa");
			int vacancies=Integer.parseInt(req.getParameter("number_vacancies"));
			
			JobsPojo jobs=new JobsPojo();
			jobs.setTitle(title);
			jobs.setDescriptions(description);
			jobs.setSkills(skills);
			jobs.setCompany(company);
			jobs.setLocation(location);
			jobs.setExperience(experience);
			jobs.setPackageLPA(packgeLPA);
			jobs.setVacancies(vacancies);
			jobs.setEmployerId(employerId);
			boolean result=JobsDao.postJob(jobs);
			//System.out.println("result is "+result);
			if(result) {
				resp.sendRedirect("EmployerDashboardServlet?success=1");
			}else {
				resp.sendRedirect("EmployerDashboardServlet?error=1");
			}
			
		} catch (Exception ex) {
			ex.printStackTrace();
			resp.sendRedirect("EmployerDashboardServlet?error=1");		
		}
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("no need to doGet method on a postJObServelt");
	}

}
