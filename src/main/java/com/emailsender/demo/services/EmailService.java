package com.emailsender.demo.services;

import java.io.File;

public interface EmailService {
    // send simple mail for to person
    void sendEmail (String to,String subject,String message);

    // send email with attachment
    void sendEmail (String to, String subject, String message, File file);

}
