package com.mail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${app.sender.email}")
    private String senderEmail;

    public EmailResponse sendEmail(EmailRequest request) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);
        message.setTo(request.getReceiverMail());
        message.setSubject(request.getSubject());
        message.setText(request.getBody());

        mailSender.send(message);

        return new EmailResponse(
                request.getReceiverMail(),
                senderEmail,
                "SUCCESS",
                "Email sent successfully"
        );
    }
}
