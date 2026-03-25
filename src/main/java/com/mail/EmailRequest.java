package com.mail;

import lombok.Data;

@Data
public class EmailRequest {
    private String receiverMail;
    private String subject;
    private String body;
}
