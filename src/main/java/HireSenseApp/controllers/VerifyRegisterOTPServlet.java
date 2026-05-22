package HireSenseApp.controllers;

import java.io.IOException;

import HireSenseApp.Pojo.UsersPojo;
import HireSenseApp.dao.UsersDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class VerifyRegisterOTPServlet extends HttpServlet{
	private static final long serialVersionUID=1L; 
@Override
protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	//System.out.println("Verify servelt is open");
	String inputOtp=req.getParameter("otp");
	HttpSession session=req.getSession();
	String actualOtp =(String)session.getAttribute("regOtp");
	if(inputOtp.equals(actualOtp))
	{
		String name =(String)session.getAttribute("regName");
		String email =(String)session.getAttribute("regEmail");
		String password =(String)session.getAttribute("regPass");
		String role =(String)session.getAttribute("regRole");
		
		UsersPojo user=new UsersPojo(0,name,email,password,role,"active",null);
		try {
			UsersDao.registerUsers(user);
			session.removeAttribute("regOtp");
			resp.sendRedirect("JspFiles/login.jsp?registered=true");
			
		} catch (Exception ex) {
			throw new ServletException("Error on OTP Verification/registration "+ex.getMessage());
		}
	}else {
		resp.sendRedirect("JspFiles/register.jsp?showOtp=ture&error=invalid");
	}

  }
}
