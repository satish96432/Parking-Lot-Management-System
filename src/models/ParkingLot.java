package models;

import jakarta.persistence.*;

import enums.BillAmountCalculationStrategyType;
import enums.ParkingLotStatus;
import enums.SlotAssignmentStrategyType;
import enums.VehicleType;

import java.util.List;

@Entity
@Table(name="parkingLot")
public class ParkingLot extends BaseModel {
    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="location_id")
    private Location location;
    @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="parking_lot_floors", joinColumns=@JoinColumn(name="lot_id"), inverseJoinColumns=@JoinColumn(name="floor_id"))
    private List<ParkingFloor> parkingFloors;
    @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="parking_lot_gates", joinColumns=@JoinColumn(name="lot_id"), inverseJoinColumns=@JoinColumn(name="gate_id"))
    private List<Gate> gates;
    @ElementCollection(fetch=FetchType.EAGER) @Enumerated(EnumType.STRING) @CollectionTable(name="lot_vehicle_types", joinColumns=@JoinColumn(name="lot_id")) @Column(name="vehicle_type")
    private List<VehicleType> supportedVehicleTypes;
    @Enumerated(EnumType.STRING)
    private ParkingLotStatus parkingLotStatus;
    @Enumerated(EnumType.STRING)
    private SlotAssignmentStrategyType slotAssignmentStrategyType;
    @Enumerated(EnumType.STRING)
    private BillAmountCalculationStrategyType billAmountCalculationStrategyType;

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public List<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }

    public void setParkingFloors(List<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
    }

    public List<Gate> getGates() {
        return gates;
    }

    public void setGates(List<Gate> gates) {
        this.gates = gates;
    }

    public List<VehicleType> getSupportedVehicleTypes() {
        return supportedVehicleTypes;
    }

    public void setSupportedVehicleTypes(List<VehicleType> supportedVehicleTypes) {
        this.supportedVehicleTypes = supportedVehicleTypes;
    }

    public ParkingLotStatus getParkingLotStatus() {
        return parkingLotStatus;
    }

    public void setParkingLotStatus(ParkingLotStatus parkingLotStatus) {
        this.parkingLotStatus = parkingLotStatus;
    }

    public SlotAssignmentStrategyType getSlotAssignmentStrategyType() {
        return slotAssignmentStrategyType;
    }

    public void setSlotAssignmentStrategyType(SlotAssignmentStrategyType slotAssignmentStrategyType) {
        this.slotAssignmentStrategyType = slotAssignmentStrategyType;
    }

    public BillAmountCalculationStrategyType getBillAmountCalculationStrategyType() {
        return billAmountCalculationStrategyType;
    }

    public void setBillAmountCalculationStrategyType(BillAmountCalculationStrategyType billAmountCalculationStrategyType) {
        this.billAmountCalculationStrategyType = billAmountCalculationStrategyType;
    }
}
