
package strategies;

import enums.PaymentMode;
import enums.PaymentStatus;
import models.Payment;

public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        Payment cashPayment = new Payment();

        cashPayment.setAmount(amount);
        cashPayment.setPaymentMode(PaymentMode.CASH);
        cashPayment.setPaymentStatus(PaymentStatus.SUCCESS);
        cashPayment.setReferenceNumber(
            "CASH-" + System.currentTimeMillis()
        );

        return cashPayment;
    }
}
