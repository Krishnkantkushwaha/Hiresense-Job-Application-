package HireSenseApp.utils;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

public class MailUtil {
	
public static void sentTextEmail(String recepientEmailId,String subject,String body)throws MessagingException
{
	Session sess= MailConfig.getSession();
	Message message=new MimeMessage(sess);
	InternetAddress []addr=InternetAddress.parse(recepientEmailId);
    message.setRecipients(Message.RecipientType.TO, addr);
    message.setSubject(subject);
    message.setText(body);
    Transport.send(message);    
    System.out.println("Mail sent successfully!");   
}

//public static void main(String[] args)throws MessagingException
//{
//	sentTextEmail("technoh207@gmail.com", "test to java project", "Hello i am krishnkant");
//}


	public static void sendApplicatonConfirmation(String name,String toEmail,String jobTitle,String company)throws MessagingException
	{
		String subject="✔️Application Submitted -"+jobTitle;
		String bodyString="Dear "+name+",\n\nYouhave successfully applied for the position of "+jobTitle+" at "+company+"\n";
		bodyString+="We wish you best of luck \n\n";
		bodyString+="Regards, Team Hiresense";
		sentTextEmail(toEmail, subject, bodyString);
		
	}
	
	public static void sendNewApplicationNotificationToEmployer(String empName,String toEmail,String applicationName,String jobTitle)throws MessagingException
	{
		String subject="✔️New Application Received";
		String bodyString="\n\nDear "+empName+",\n\n new candidate ("+applicationName+") has applied for "+jobTitle;
		bodyString+="\n\n You can rview the applicant detail's in your dashboard \n\n";
		bodyString+="Regards, Team Hiresense";
		sentTextEmail(toEmail, subject, bodyString);
		
		
	}
}
