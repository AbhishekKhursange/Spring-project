package com.mail;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailResponse {
    private String receiverMail;
    private String senderMail;
    private String status;
    private String message;
}
