package com.codewithlei.vendora.common.email;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;

    @Async
    public void sendSellerApplicationConfirmation(String email, String body) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");

        helper.setTo(email);
        helper.setSubject("Your Seller Application Has Been Received");
        helper.setText(body, true);

        mailSender.send(message);
    }
    public String confirmationSeller(String firstname, String lastname, String email) {
        return """
        <p>Hi %s %s,</p>

        <p>Thank you for applying to become a seller on our Vendora marketplace.</p>

        <p>We have received your application and our team is now reviewing it. \
        This usually takes 1 to 3 business days, and our team will email you at \
        <strong>%s</strong> once a decision has been made.</p>

        <p>In the meantime, there is nothing else you need to do.</p>

        <p>If you did not submit this application, please ignore this email \
        or contact our support team.</p>

        <p>Best regards,<br>
        The Vendora Marketplace Team</p>
        """.formatted(firstname, lastname, email);
    }

    public String approvalSeller(String firstname, String lastname, String shopName) {
        return """
        <p>Hi %s %s,</p>

        <p>Great news! Your application to sell on Vendora has been approved, \
        and <strong>%s</strong> is now a seller account.</p>

        <p>To get started, please log in again so your seller tools are unlocked. \
        If you are already logged in, log out first and then log back in.</p>

        <p>Once you are in, you can add your products, set your prices and stock, \
        and start receiving orders.</p>

        <p>If you have any questions, please contact our support team.</p>

        <p>Welcome to Vendora!</p>

        <p>Best regards,<br>
        The Vendora Marketplace Team</p>
        """.formatted(firstname, lastname, shopName);
    }
}
