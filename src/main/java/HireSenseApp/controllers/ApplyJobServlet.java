package HireSenseApp.controllers;

import java.io.IOException;
import java.util.List;

import org.json.JSONObject;

import HireSenseApp.Pojo.ApplicationsPojo;
import HireSenseApp.Pojo.JobsPojo;
import HireSenseApp.Pojo.ResumeAnalysisLogsPojo;
import HireSenseApp.Pojo.UsersPojo;
import HireSenseApp.dao.ApplicationsDao;
import HireSenseApp.dao.JobsDao;
import HireSenseApp.dao.ResumeAnalysisDao;
import HireSenseApp.dao.UsersDao;
import HireSenseApp.utils.MailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ApplyJobServlet  extends HttpServlet{
	private static final long serialVersionUID=1L;
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//System.out.println("applyjobServlet is come ");
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null)
		{
			resp.sendRedirect("JspFiles/login.jsp");
		}
		
		int userId=(Integer)session.getAttribute("userId");
		int jobId=Integer.parseInt(req.getParameter("jobId"));
		int score=Integer.parseInt(req.getParameter("score"));
		try {
			String resumePath="N/A";
			List<ResumeAnalysisLogsPojo> logs=ResumeAnalysisDao.getLogsByUser(userId);
			if(!logs.isEmpty())
			{
				String resultJosn=logs.get(0).getJsonData();
				JSONObject object=new JSONObject(resultJosn);
				JSONObject data=object.getJSONObject("data");
				resumePath=data.optString("resumePath","N/A");
				
			}
			ApplicationsPojo app=new ApplicationsPojo(0,userId,jobId,resumePath,score,"applied",null);
			ApplicationsDao.apply(app);
			UsersPojo user1=UsersDao.getUserById(userId);
			JobsPojo job=JobsDao.getJobById(jobId);
			MailUtil.sendApplicatonConfirmation(user1.getUserName(), user1.getEmailId(), job.getTitle(), job.getCompany());
			UsersPojo user2=UsersDao.getUserById(job.getEmployerId());
			MailUtil.sendNewApplicationNotificationToEmployer(user2.getUserName(), user2.getEmailId(), user1.getUserName(), job.getTitle());
			
			resp.sendRedirect("JspFiles/userDashboard.jsp?success=applied");
		} catch (Exception ex) {
			ex.printStackTrace();			
			resp.sendRedirect("JspFiles/userDashboard.jsp?errre=apply_failed");

		}
	}

}
