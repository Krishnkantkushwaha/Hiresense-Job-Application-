package HireSenseApp.controllers;

import java.io.IOException;

import javax.mail.MessagingException;

import HireSenseApp.utils.MailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class SendRegisterOTPServlet extends HttpServlet {
	private static final long serialVersionUID=1L;
@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession();
		
		String username=request.getParameter("name");
		String email=request.getParameter("emailid");
		String password=request.getParameter("pass");
		String role=request.getParameter("role");
		String otp=String.valueOf((int)(Math.random()*900000)+100000);
		session.setAttribute("regOtp", otp);
		session.setAttribute("regName", username);
		session.setAttribute("regEmail", email);
		session.setAttribute("regRole", role);
		session.setAttribute("regPass", password);
		String appName=(String)super.getServletContext().getAttribute("appName");
		try {
			MailUtil.sentTextEmail(email,"Your OTP For"+appName+"Registration" ," Hi "+username+" \n\nYour OTP to corner the Registration process is "+otp);
			response.sendRedirect("JspFiles/register.jsp?showOtp=true");
		} catch (MessagingException ex) {
			throw new ServletException("Error in sending mail"+ex.getMessage());
			
		}
	}

}
