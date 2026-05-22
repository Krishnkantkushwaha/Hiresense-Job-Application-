package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.dao.UsersDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class BlockUserServlet  extends HttpServlet{
	private static final long serialVersionUID=1L;	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("NO need of post method inside a BlockUserServlet");
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session=req.getSession(false);
		if(session==null || session.getAttribute("userId")==null || !"admin".equals(session.getAttribute("userRole")))
		{
			resp.sendRedirect("JspFiles/login.jsp");
			return ;
		}
		
		try {
			int adminId=Integer.parseInt(req.getParameter("userId"));
			String status=req.getParameter("status");
			int result=UsersDao.updatestatus(adminId, status);
			if(result<1)
			{
				resp.sendRedirect("AdminDashboardServlet?error=1");	
				return;
			}
			
			resp.sendRedirect("AdminDashboardServlet?success=1");			
		}catch (Exception ex) {
			ex.printStackTrace();
			resp.sendRedirect("AdminDashboardServlet?error=1");			
		}
	}
}
