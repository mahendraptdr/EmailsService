package com.emailsender.demo;

import com.emailsender.demo.services.serviceimp.EmailServiceImp;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;

@SpringBootTest
public class EmailTest {
    @Autowired
    EmailServiceImp emailServiceImp;
    @Test
    void sendEmail ()
    {
        emailServiceImp.sendEmail("patidarmahendra429@gmail.com","Test","Hello Mahendra");
    }

    @Test
    void sendMimeMail()
    {
        emailServiceImp.sendEmail("patidarmahendra429@gmail.com", "patidar Garage","Thank you", new File("C://Users//PCLP//Documents//gateslip.pdf"));

    }

}
