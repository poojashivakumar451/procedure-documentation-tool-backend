package com.procedure.documentationtool.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public EmailService(JavaMailSender mailSender, TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendReminderEmail(String to, String username) throws MessagingException {
        sendEmail(to, username, "Procedure Reminder", "email-reminder");
    }

    public void sendDeadlineAlert(String to, String procedureTitle, String deadline) throws MessagingException {
        Context context = new Context();
        context.setVariable("title", procedureTitle);
        context.setVariable("deadline", deadline);
        String process = templateEngine.process("email-deadline", context);

        sendEmailRaw(to, "Urgent: Upcoming Deadline - " + procedureTitle, process);
    }

    private void sendEmail(String to, String username, String subject, String template) throws MessagingException {
        Context context = new Context();
        context.setVariable("username", username);
        String process = templateEngine.process(template, context);
        sendEmailRaw(to, subject, process);
    }

    private void sendEmailRaw(String to, String subject, String body) throws MessagingException {
        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
        helper.setSubject(subject);
        helper.setText(body, true);
        helper.setTo(to);
        mailSender.send(mimeMessage);
    }
}
