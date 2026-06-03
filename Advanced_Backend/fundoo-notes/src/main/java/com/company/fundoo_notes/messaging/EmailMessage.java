package com.company.fundoo_notes.messaging;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// This is the message object sent to RabbitMQ queue
// Must be serializable — Jackson converts it to JSON
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailMessage {

    private String to;
    private String subject;
    private String body;
    private String type; // REGISTRATION, PASSWORD_RESET, REMINDER
}