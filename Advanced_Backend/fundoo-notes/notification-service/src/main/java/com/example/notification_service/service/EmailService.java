package com.example.notification_service.service;

import com.example.notification_service.exception.MailSendingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @Value("${spring.mail.username:no-reply@fundoo.com}")
    private String fromAddress;

    /**
     * Sends a simple text email asynchronously.
     */
    @Async
    public void sendEmailAsync(String to, String subject, String body) {
        sendEmail(to, subject, body);
    }

    /**
     * Sends a simple text email synchronously.
     */
    public void sendEmail(String to, String subject, String body) {
        if (mailSender == null) {
            throw new MailSendingException("JavaMailSender bean is not initialized. Email could not be sent to: " + to);
        }
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            mailSender.send(message);
            log.info("📧 Text email successfully sent to: {}", to);
        } catch (Exception e) {
            throw new MailSendingException("Failed to send text email to " + to + ": " + e.getMessage(), e);
        }
    }

    /**
     * Sends an HTML email asynchronously.
     */
    @Async
    public void sendHtmlEmailAsync(String to, String subject, String htmlBody) {
        sendHtmlEmail(to, subject, htmlBody);
    }

    /**
     * Sends an HTML email synchronously.
     */
    public void sendHtmlEmail(String to, String subject, String htmlBody) {
        if (mailSender == null) {
            throw new MailSendingException("JavaMailSender bean is not initialized. HTML Email could not be sent to: " + to);
        }
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(fromAddress);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlBody, true); // true indicates HTML content
            mailSender.send(message);
            log.info("📧 HTML email successfully sent to: {}", to);
        } catch (Exception e) {
            throw new MailSendingException("Failed to send HTML email to " + to + ": " + e.getMessage(), e);
        }
    }
}
