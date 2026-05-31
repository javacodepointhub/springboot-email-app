package com.javacodepoint.email.service;

import com.javacodepoint.email.model.EmailRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(EmailRequest request)
            throws MessagingException {

        System.out.println("=================================");
        System.out.println("Starting email sending process");
        System.out.println("To      : " + request.getTo());
        System.out.println("CC      : " + request.getCc());
        System.out.println("BCC     : " + request.getBcc());
        System.out.println("Subject : " + request.getSubject());
        System.out.println("=================================");

        try {

            MimeMessage message =
                    mailSender.createMimeMessage();

            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true);

            helper.setTo(request.getTo());

            if (request.getCc() != null &&
                    !request.getCc().isBlank()) {
                helper.setCc(request.getCc());
            }

            if (request.getBcc() != null &&
                    !request.getBcc().isBlank()) {
                helper.setBcc(request.getBcc());
            }

            helper.setSubject(request.getSubject());
            helper.setText(request.getBody());

            mailSender.send(message);

            System.out.println("Email sent successfully.");

        } catch (MailException ex) {

            System.out.println("MailException occurred.");
            ex.printStackTrace();

            throw new RuntimeException(
                    "Unable to send email. Please verify the email addresses and SMTP configuration."
            );

        } catch (MessagingException ex) {

            System.out.println("MessagingException occurred.");
            ex.printStackTrace();

            throw ex;

        } catch (Exception ex) {

            System.out.println("Unexpected error occurred.");
            ex.printStackTrace();

            throw new RuntimeException(
                    "Unexpected error occurred while sending email."
            );
        }
    }
}