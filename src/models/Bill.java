package models;

import jakarta.persistence.*;

import enums.BillStatus;

import java.util.Date;
import java.util.List;

@Entity
@Table(name="bill")
public class Bill extends BaseModel {
    private String billNumber;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="ticket_id")
    private Ticket ticket;
    private Date exitTime;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="exit_gate_id")
    private Gate gateGeneratedAt;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="operator_id")
    private Operator generatedBy;
    private double amount;
    @OneToMany(cascade=CascadeType.ALL, fetch=FetchType.EAGER) @JoinColumn(name="bill_id")
    private List<Payment> payments;
    @Enumerated(EnumType.STRING)
    private BillStatus billStatus;

    public String getBillNumber() {
        return billNumber;
    }

    public void setBillNumber(String billNumber) {
        this.billNumber = billNumber;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }

    public Date getExitTime() {
        return exitTime;
    }

    public void setExitTime(Date exitTime) {
        this.exitTime = exitTime;
    }

    public Gate getGateGeneratedAt() {
        return gateGeneratedAt;
    }

    public void setGateGeneratedAt(Gate gateGeneratedAt) {
        this.gateGeneratedAt = gateGeneratedAt;
    }

    public Operator getGeneratedBy() {
        return generatedBy;
    }

    public void setGeneratedBy(Operator generatedBy) {
        this.generatedBy = generatedBy;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }

    public BillStatus getBillStatus() {
        return billStatus;
    }

    public void setBillStatus(BillStatus billStatus) {
        this.billStatus = billStatus;
    }
}
