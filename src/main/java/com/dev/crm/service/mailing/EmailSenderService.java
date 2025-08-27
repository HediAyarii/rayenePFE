package com.dev.crm.service.mailing;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;

@Service
@RequiredArgsConstructor
public class EmailSenderService {

    private final JavaMailSender mailSender;

    @Value("${spring.application.name}")
    private String platformName;

    @Value("${spring.mail.username}")
    private String senderEmail;

    public void sendClientAccountCreationEmail(String email, String rawPassword) throws MessagingException, UnsupportedEncodingException {
        String subject = "Bienvenue sur notre plateforme !";
        String text = "<p>Bonjour,</p>" +
                "<p>Vous avez été ajouté en tant que client sur notre plateforme CRM Tech.</p>" +
                "<p><b>Email de connexion :</b> " + email + "<br>" +
                "<b>Mot de passe :</b> " + rawPassword + "</p>" +
                "<p>Merci de vous connecter et de changer votre mot de passe dès que possible.</p>";

        sendHtmlEmail(email, subject, text);
    }

    private void sendHtmlEmail(String receiverEmail, String subject, String htmlContent) throws MessagingException, UnsupportedEncodingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom(senderEmail, platformName);
        helper.setTo(receiverEmail);
        helper.setSubject(subject);
        helper.setText(htmlContent, true);
        mailSender.send(message);
    }

}
