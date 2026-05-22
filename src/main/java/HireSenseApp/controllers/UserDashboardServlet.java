package HireSenseApp.controllers;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.json.JSONObject;

import HireSenseApp.Pojo.ApplicationsPojo;
import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.Pojo.ResumeAnalysisLogsPojo;
import HireSenseApp.dao.ApplicationsDao;
import HireSenseApp.dao.JobsDao;
import HireSenseApp.dao.ResumeAnalysisDao;
import HireSenseApp.utils.AffindaAPI;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UserDashboardServlet extends HttpServlet{
	private static final long serialVersionUID = 1L;
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//System.out.println("userdashboard servlet line no 28 ");
		HttpSession session=req.getSession(false);
		  if(session==null||session.getAttribute("userId")==null) {
		   resp.sendRedirect("JspFiles/login.jsp");
		   return;
		  }
		 // System.out.println("userDashboard servlet line no 34 after false the condition of if()");
		  int userId=(Integer)session.getAttribute("userId");
		  String search=req.getParameter("search");
		  String sort=req.getParameter("sort");
		  String location=req.getParameter("location");
		  String experience=req.getParameter("experience");
		  String packageLpa=req.getParameter("packageLpa");
		//  System.out.println(" before try userId: "+userId+" sort: "+sort+" location "+location+" experiecne: "+experience+" package : "+packageLpa);
		  try {
		   List<ResumeAnalysisLogsPojo>logs=ResumeAnalysisDao.getLogsByUser(userId);
		   boolean resumeUploaded=!logs.isEmpty();
		   List<String>userSkills=null;
		   if(resumeUploaded) {
		    JSONObject obj=new JSONObject(logs.get(0).getJsonData());
		    userSkills=AffindaAPI.extractSkills(obj.toString());    
		   }
		   List<JobsPojo>jobs=JobsDao.getAllJobsForUserDashboard(search, sort, location, experience, packageLpa);
		   if(resumeUploaded && userSkills!=null) {
		    for(JobsPojo job:jobs) {
		     int score=AffindaAPI.calculateMatchScore(job.getSkills(),userSkills);
		     job.setScore(score);
		    }
		   }
		   List<ApplicationsPojo>appliedList=ApplicationsDao.getApplicationsByUser(userId);
		   Set<Integer>appliedJobIds=new HashSet<>();
		   for(ApplicationsPojo app:appliedList) {
		     appliedJobIds.add(app.getJobId()); 
		   }
		   req.setAttribute("jobs",jobs);
		   req.setAttribute("appliedJobIds",appliedJobIds);
		   req.setAttribute("search",search);
		   req.setAttribute("sort",sort);
		   req.setAttribute("location",location);
		   req.setAttribute("experience",experience);
		   req.setAttribute("packageLpa",packageLpa);
		   req.setAttribute("resumeUploaded",resumeUploaded);
		   RequestDispatcher rd=req.getRequestDispatcher("JspFiles/userDashboard.jsp");
		   rd.forward(req, resp);   
		  }catch(Exception ex) {
		   ex.printStackTrace();
		   resp.sendRedirect("JspFiles/error.jsp");
		  }
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("Userdashboardservlet doPost method is not make because it is not need!");
	}

}
