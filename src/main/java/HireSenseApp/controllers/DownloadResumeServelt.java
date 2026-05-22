package HireSenseApp.controllers;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DownloadResumeServelt  extends HttpServlet{
	private static final long serialVersionUID=1L;

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String resumePath=req.getParameter("path");
		if(resumePath ==null || !new File(resumePath).exists())
		{
			resp.sendError(HttpServletResponse.SC_NOT_FOUND);
			return;
		}
		File file=new File(resumePath);
		resp.setContentType("application/pdf");
		resp.setHeader("Content description", "attachment;filename\""+file.getName()+"\"");
		
		try(FileInputStream inputStream=new FileInputStream(file); OutputStream outputStream=resp.getOutputStream())
		{
			byte [] buffer=new byte[1024];
			int byteRead;
			while((byteRead=inputStream.read(buffer))!=-1)
			{
				outputStream.write(buffer,0,byteRead);
			}
		}
				
	}

}
