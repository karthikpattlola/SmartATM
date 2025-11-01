package util;

import javax.mail.*;
import javax.mail.internet.*;
import java.util.Properties;

public class EmailUtil {
    private static final String SMTP_HOST = "smtp.gmail.com";
    private static final String USERNAME = "yourgmail@gmail.com";  // Your Gmail
    private static final String PASSWORD = "your_app_password";    // App password

    public static void sendOTP(String toEmail, String otp) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", SMTP_HOST);
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(USERNAME, PASSWORD);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(USERNAME));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(toEmail));
            message.setSubject("ATM OTP Verification");
            message.setText("Your OTP is: " + otp + ". Valid for 5 mins.");

            Transport.send(message);
            System.out.println("OTP sent to " + toEmail);
        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send OTP", e);
        }
    }
}