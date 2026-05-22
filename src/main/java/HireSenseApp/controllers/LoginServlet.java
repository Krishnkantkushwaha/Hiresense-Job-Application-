package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.Pojo.UsersPojo;
import HireSenseApp.dao.UsersDao;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email=req.getParameter("emailtxt");
		System.out.println("email is "+email);
		String password=req.getParameter("pass");
		try {
			UsersPojo user=UsersDao.getUserByEmail(email);
			
			if(user!=null && password.equals(user.getPassword()) && "active".equals(user.getStatus()) )
			{				
				HttpSession session=req.getSession();
			  	session.setAttribute("userId", user.getId());
				session.setAttribute("userRole", user.getRole());
				session.setAttribute("userName", user.getUserName());
				
				switch(user.getRole())
				{
				case "admin":
					resp.sendRedirect("AdminDashboardServlet");
					break;
				case "employer":
					
					resp.sendRedirect("EmployerDashboardServlet");
					break;
				default:
					resp.sendRedirect("UserDashboardServlet");
				}
				
			}else {
				req.setAttribute("error","Invalid Email Id or Password please  try again !");
				RequestDispatcher rd=req.getRequestDispatcher("JspFiles/login.jsp");
				rd.forward(req, resp);
			}
		}catch(Exception ex){
			throw new ServletException("Login Faild: "+ex.getMessage());
		}
	}

}
