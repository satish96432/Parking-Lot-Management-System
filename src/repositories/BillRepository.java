package repositories;
import models.Bill;
public class BillRepository {private final RepositorySupport<Bill> db=new RepositorySupport<>(Bill.class);public Bill saveBill(Bill x){return db.save(x);}}
