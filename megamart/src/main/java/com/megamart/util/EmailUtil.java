package com.megamart.util;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmailUtil {

    private final JavaMailSender mailSender;

    public void sendEmail(
            String to,
            String subject,
            String body) {

        SimpleMailMessage message =
                new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }

    public void sendOrderConfirmation(
            String to,
            String orderDetails) {
        sendEmail(
                to,
                "Order Confirmed - MegaMart",
                "Your order has been confirmed!\n\n"
                        + orderDetails);
    }

    public void sendWelcomeEmail(
            String to,
            String name) {
        sendEmail(
                to,
                "Welcome to MegaMart!",
                "Dear " + name + ",\n\n"
                        + "Welcome to MegaMart!\n"
                        + "Happy Shopping!");
    }
}
