package models;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name="ticket")
public class Ticket extends BaseModel {
    private String ticketNumber;
    private Date entryTime;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="vehicle_id")
    private Vehicle vehicle;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="slot_id")
    private ParkingSlot parkingSlot;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="entry_gate_id")
    private Gate gateGeneratedAt;
    @ManyToOne(fetch=FetchType.EAGER) @JoinColumn(name="operator_id")
    private Operator generatedBy;

    public String getTicketNumber() {
        return ticketNumber;
    }

    public void setTicketNumber(String ticketNumber) {
        this.ticketNumber = ticketNumber;
    }

    public Date getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(Date entryTime) {
        this.entryTime = entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public void setParkingSlot(ParkingSlot parkingSlot) {
        this.parkingSlot = parkingSlot;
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
}
