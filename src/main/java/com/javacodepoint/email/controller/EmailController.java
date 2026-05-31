package com.javacodepoint.email.controller;

import com.javacodepoint.email.model.EmailRequest;
import com.javacodepoint.email.service.EmailService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "emailRequest",
                new EmailRequest());

        return "email-form";
    }

    @PostMapping("/send")
    public String sendEmail(
            @ModelAttribute EmailRequest request,
            Model model) {

        try {

            emailService.sendEmail(request);

            model.addAttribute(
                    "success",
                    "Email sent successfully.");

            System.out.println(
                    "Controller: Email sent successfully.");

        } catch (Exception ex) {

            System.out.println(
                    "Controller: Email sending failed.");

            ex.printStackTrace();

            model.addAttribute(
                    "error",
                    ex.getMessage());
        }

        model.addAttribute(
                "emailRequest",
                new EmailRequest());

        return "email-form";
    }
}