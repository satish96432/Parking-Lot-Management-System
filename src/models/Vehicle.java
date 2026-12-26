package models;

import jakarta.persistence.*;

import enums.VehicleType;

@Entity
@Table(name="vehicle")
public class Vehicle extends BaseModel {
    private String number;
    @Enumerated(EnumType.STRING)
    private VehicleType vehicleType;
    private String ownerName;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }
}
