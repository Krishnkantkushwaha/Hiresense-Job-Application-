package HireSenseApp.utils;

import java.util.Properties;

import javax.mail.Session;

public class MailConfig {
	final static String USERNAME = "technoh207@gmail.com";//change the gmail that password will change
    final static String PASSWORD = "chyo kmif nhbj qwkt";// this password is other gmail
	public static Session getSession()
	{
		Properties prop = new Properties();
	    prop.put("mail.smtp.host", "smtp.gmail.com");
       prop.put("mail.smtp.port", "465");
       prop.put("mail.smtp.auth", "true");
       prop.put("mail.smtp.socketFactory.port", "465");
       prop.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
       
       MyAuthenticator auth=new MyAuthenticator(USERNAME,PASSWORD );
       return Session.getInstance(prop,auth);	 
	}
 
}
