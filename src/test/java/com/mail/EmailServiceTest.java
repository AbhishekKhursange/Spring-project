package com.mail;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.any;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.util.ReflectionTestUtils;

@ExtendWith(MockitoExtension.class)   // PURE Mockito
class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;   // fake dependency

    @InjectMocks
    private EmailService emailService;   // real service

    @Test
    void sendEmail_success() {

        // @Value doesn't work in Mockito → set manually
        ReflectionTestUtils.setField(
                emailService,
                "senderEmail",
                "sender@gmail.com"
        );

        // Arrange
        EmailRequest request = new EmailRequest();
        request.setReceiverMail("test@gmail.com");
        request.setSubject("Test Subject");
        request.setBody("Hello");

        // Act
        EmailResponse response = emailService.sendEmail(request);

        // Assert
        verify(mailSender, times(1))
                .send(any(SimpleMailMessage.class));

        assertEquals("SUCCESS", response.getStatus());
        assertEquals("Email sent successfully", response.getMessage());
    }
}