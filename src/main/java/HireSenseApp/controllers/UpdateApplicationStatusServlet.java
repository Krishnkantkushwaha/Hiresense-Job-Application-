package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.dao.ApplicationsDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class UpdateApplicationStatusServlet extends HttpServlet{
	private static final long serialVersionUID=1L;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"employer".equals(session.getAttribute("userRole"))) {
			resp.sendRedirect("JspFiles/login.jsp");
			return;
		}
		
		try {
			int appId=Integer.parseInt(req.getParameter("appId"));
			int jobId=Integer.parseInt(req.getParameter("jobId"));
			String status=req.getParameter("status");		
			boolean result=ApplicationsDao.updateApplicationStatus(appId, status);
			if(result)
			{
				resp.sendRedirect("ViewApplicationServlet?jobId="+jobId+"&status="+status);
				return;
			}else {
				resp.sendRedirect("ViewApplicationServlet?jobId="+jobId+"&error=failed");
				return;
			}
			
		}catch (Exception ex) {
			ex.printStackTrace();
			resp.sendRedirect("Update application staus failed!");
			
		}
		
		
	}
}
