package SOLID.SingleResponsibilityPrinciple;

public class MailService {
    public void sendMail(String toEmail, String subject, String body) {
        System.out.println("Mail sent to " + toEmail);
    }
}

