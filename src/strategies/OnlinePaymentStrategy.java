
package strategies;

import enums.PaymentMode;
import enums.PaymentStatus;
import models.Payment;

public class OnlinePaymentStrategy implements PaymentStrategy {

    @Override
    public Payment pay(double amount) {

        Payment onlinePayment = new Payment();

        onlinePayment.setAmount(amount);
        onlinePayment.setPaymentMode(PaymentMode.ONLINE);
        onlinePayment.setPaymentStatus(PaymentStatus.SUCCESS);
        onlinePayment.setReferenceNumber(
            "ONLINE-" + System.currentTimeMillis()
        );

        return onlinePayment;
    }
}
