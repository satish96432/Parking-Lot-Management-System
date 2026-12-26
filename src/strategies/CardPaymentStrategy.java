
package strategies;

import enums.PaymentMode;
import enums.PaymentStatus;
import models.Payment;

public class CardPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        Payment cardPayment = new Payment();

        cardPayment.setAmount(amount);
        cardPayment.setPaymentMode(PaymentMode.CARD);
        cardPayment.setPaymentStatus(PaymentStatus.SUCCESS);
        cardPayment.setReferenceNumber(
            "CARD-" + System.currentTimeMillis()
        );

        return cardPayment;
    }
}
