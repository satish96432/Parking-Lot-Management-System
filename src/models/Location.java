package models;

import jakarta.persistence.*;

@Entity
@Table(name="location")
public class Location extends BaseModel {
    @Column(length=255)
    private String address;
    @Column(length=100)
    private String city;
    private int zipCode;
    @Column(length=100)
    private String state;
    @Column(length=100)
    private String country;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getZipCode() {
        return zipCode;
    }

    public void setZipCode(int zipCode) {
        this.zipCode = zipCode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
}
