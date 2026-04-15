package entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "phones")
@PrimaryKeyJoinColumn(name = "id")
public class Phone extends Product {
    @Column(name = "screen_size")
    private Double screenSize;
    @Column(name = "battery_capacity")
    private Integer batteryCapacity;
    @Column(name = "camera_pixels")
    private Integer cameraMP;

    public Phone() {
    }

    public Phone(String productId, String name, Double price, Integer quantity, Integer warranty, String productType, String productBrand, boolean isDefective, Double screenSize, Integer batteryCapacity, Integer cameraMP) {
        super(productId, name, price, quantity, warranty, productType, productBrand, isDefective);
        this.screenSize = screenSize;
        this.batteryCapacity = batteryCapacity;
        this.cameraMP = cameraMP;
    }

    public Double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(Double screenSize) {
        this.screenSize = screenSize;
    }

    public Integer getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(Integer batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public Integer getCameraMP() {
        return cameraMP;
    }

    public void setCameraMP(Integer cameraMP) {
        this.cameraMP = cameraMP;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "screenSize=" + screenSize +
                ", batteryCapacity=" + batteryCapacity +
                ", cameraMP=" + cameraMP +
                '}';
    }
}
