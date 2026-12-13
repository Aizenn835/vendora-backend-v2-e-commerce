package com.codewithlei.vendora.common.email;

import com.codewithlei.vendora.common.email.dto.SellerApprovalEmailEvent;
import com.codewithlei.vendora.common.email.dto.SellerConfirmationEmailEvent;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class SellerApplicationListener {
    private final EmailService emailService;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleConfirmationEmail(SellerConfirmationEmailEvent event) throws MessagingException {
        String body = emailService.confirmationSeller(event.firstname() , event.lastname() , event.email());
        emailService.sendSellerApplicationConfirmation(event.email() , body);
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleApprovalEmail(SellerApprovalEmailEvent event) throws MessagingException{
        String body = emailService.approvalSeller(event.firstname() , event.lastname() , event.shopName());
        emailService.sendSellerApplicationConfirmation(event.email() , body);
    }

}
