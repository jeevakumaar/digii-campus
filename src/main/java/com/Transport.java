package com.digicampus.mobility;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "transports")
public class Transport {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String vehicleNumber;
private String vehicleType;
private Integer capacity;
private String driverName;
private String status;

public Transport() {
}

public Long getId() {
    return id;
}

public String getVehicleNumber() {
    return vehicleNumber;
}

public void setVehicleNumber(String vehicleNumber) {
    this.vehicleNumber = vehicleNumber;
}

public String getVehicleType() {
    return vehicleType;
}

public void setVehicleType(String vehicleType) {
    this.vehicleType = vehicleType;
}

public Integer getCapacity() {
    return capacity;
}

public void setCapacity(Integer capacity) {
    this.capacity = capacity;
}

public String getDriverName() {
    return driverName;
}

public void setDriverName(String driverName) {
    this.driverName = driverName;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}

}
