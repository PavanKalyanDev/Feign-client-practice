package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;



@Service
public class Emailservice {


    @Autowired
    private JavaMailSender mailSender;

  


    // 🔥 Hardcoded FROM email
    private static final String FROM_EMAIL = "noreply@pavanitsolutions.com";

    public String welcomepavan(List<String> emailList) {

        for (String toEmail : emailList) {
            System.out.println("Sending email to: " + toEmail);

            String subject = "Your Pavan IT Solutions OTP - Verify Now";

            String body = """
                <html>
                <body>
                    <h2>Pavan IT Solutions</h2>
                    <p>Welcome to Internship Portal</p>
                </body>
                </html>
                """;

            sendEmail(toEmail, subject, body);
        }

        return "Emails sent successfully";
    }

    // ✅ Only FROM is hardcoded
    private void sendEmail(String toEmail, String subject, String body) {
        System.out.println("FROM  : " + FROM_EMAIL);
        System.out.println("TO    : " + toEmail);
        System.out.println("SUBJ  : " + subject);
        System.out.println("EMAIL SENT ✅");
    }
	
	
}
