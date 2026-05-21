package com.emailsender.demo.services.serviceimp;

import com.emailsender.demo.services.EmailService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;

@Service
public class EmailServiceImp implements EmailService {

    @Autowired
    private JavaMailSender javaMailSender;
    private Logger logger = LoggerFactory.getLogger(EmailServiceImp.class);

    @Override
    public void sendEmail(String to, String subject, String message) {

        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(to);
        simpleMailMessage.setFrom("ageofultrons30@gmail.com");
        simpleMailMessage.setText(message);
        simpleMailMessage.setSubject(subject);

        javaMailSender.send(simpleMailMessage);

        logger.info("email send successfully");

    }

    @Override
    public void sendEmail(String to, String subject, String message, File file) {

       MimeMessage mimeMessage = javaMailSender.createMimeMessage();
       try {

           MimeMessageHelper messageHelper =
                   new MimeMessageHelper(mimeMessage, true);
           messageHelper.setTo(to);
           messageHelper.setSubject(subject);
           messageHelper.setText(message);

           FileSystemResource fileSystemResource = new FileSystemResource(file);
           messageHelper.addAttachment("Invoice.pdf", fileSystemResource);
           javaMailSender.send(mimeMessage);
       }
       catch (MessagingException e)
       {
           System.out.println(e);
       }
       logger.info("Mime mail successfully sent");

    }
}
