package models;

import jakarta.persistence.*;

import enums.ParkingSlotStatus;
import enums.VehicleType;

import java.util.List;

@Entity
@Table(name="parkingSlot")
public class ParkingSlot extends BaseModel {
    private String slotNumber;
    @ElementCollection(fetch=FetchType.EAGER) @Enumerated(EnumType.STRING) @CollectionTable(name="slot_vehicle_types", joinColumns=@JoinColumn(name="slot_id")) @Column(name="vehicle_type")
    private List<VehicleType> allowedVehicleTypes;
    @Enumerated(EnumType.STRING)
    private ParkingSlotStatus parkingSlotStatus;
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="floor_id")
    private ParkingFloor parkingFloor;

    public String getSlotNumber() {
        return slotNumber;
    }

    public void setSlotNumber(String slotNumber) {
        this.slotNumber = slotNumber;
    }

    public List<VehicleType> getAllowedVehicleTypes() {
        return allowedVehicleTypes;
    }

    public void setAllowedVehicleTypes(List<VehicleType> allowedVehicleTypes) {
        this.allowedVehicleTypes = allowedVehicleTypes;
    }

    public ParkingSlotStatus getParkingSlotStatus() {
        return parkingSlotStatus;
    }

    public void setParkingSlotStatus(ParkingSlotStatus parkingSlotStatus) {
        this.parkingSlotStatus = parkingSlotStatus;
    }

    public ParkingFloor getParkingFloor() {
        return parkingFloor;
    }

    public void setParkingFloor(ParkingFloor parkingFloor) {
        this.parkingFloor = parkingFloor;
    }
}
