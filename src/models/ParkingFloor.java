package models;

import jakarta.persistence.*;

import enums.ParkingFloorStatus;

import java.util.List;

@Entity
@Table(name="parkingFloor")
public class ParkingFloor extends BaseModel {
    private String floorNumber;
    @OneToMany(mappedBy="parkingFloor", cascade=CascadeType.ALL, orphanRemoval=true, fetch=FetchType.EAGER)
    private List<ParkingSlot> parkingSlots;
    @Enumerated(EnumType.STRING)
    private ParkingFloorStatus parkingFloorStatus;

    public String getFloorNumber() {
        return floorNumber;
    }

    public void setFloorNumber(String floorNumber) {
        this.floorNumber = floorNumber;
    }

    public List<ParkingSlot> getParkingSlots() {
        return parkingSlots;
    }

    public void setParkingSlots(List<ParkingSlot> parkingSlots) {
        this.parkingSlots = parkingSlots;
    }

    public ParkingFloorStatus getParkingFloorStatus() {
        return parkingFloorStatus;
    }

    public void setParkingFloorStatus(ParkingFloorStatus parkingFloorStatus) {
        this.parkingFloorStatus = parkingFloorStatus;
    }
}
