package repositories;
import models.Payment;
public class PaymentRepository {private final RepositorySupport<Payment> db=new RepositorySupport<>(Payment.class);public Payment savePayment(Payment x){return db.save(x);}}
