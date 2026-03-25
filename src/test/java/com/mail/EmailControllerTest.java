package com.mail;

import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)   // PURE Mockito
class EmailControllerTest {

    @Mock
    private EmailService emailService;   // mocked dependency

    @InjectMocks
    private EmailController emailController;   // real controller

    @Test
    void sendEmail_success() {

        // Arrange
        EmailRequest request = new EmailRequest();
        request.setReceiverMail("test@gmail.com");
        request.setSubject("Hello");
        request.setBody("Mail Body");

        EmailResponse mockResponse = new EmailResponse(
                "test@gmail.com",
                "sender@gmail.com",
                "SUCCESS",
                "Email sent successfully"
        );

        when(emailService.sendEmail(request))
                .thenReturn(mockResponse);

        // Act
        ResponseEntity<EmailResponse> response =
                emailController.sendEmail(request);

        // Assert
        assertEquals(200, response.getStatusCodeValue());
        assertEquals("SUCCESS", response.getBody().getStatus());
    }
}