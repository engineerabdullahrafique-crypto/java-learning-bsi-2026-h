package dto;

public class PhoneDto {
    private Double screenSize;
    private Integer batteryCapacity;
    private Integer cameraMP;

    private String productId;
    private String name;
    private Integer quantity;
    private Integer warranty;
    private String productType;

    public PhoneDto() {
    }

    public PhoneDto(Double screenSize, Integer batteryCapacity, Integer cameraMP, String productId, String name, Integer quantity, Integer warranty, String productType) {
        this.screenSize = screenSize;
        this.batteryCapacity = batteryCapacity;
        this.cameraMP = cameraMP;
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.warranty = warranty;
        this.productType = productType;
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

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getWarranty() {
        return warranty;
    }

    public void setWarranty(Integer warranty) {
        this.warranty = warranty;
    }

    public String getProductType() {
        return productType;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    @Override
    public String toString() {
        return "PhoneDto{" +
                "screenSize=" + screenSize +
                ", batteryCapacity=" + batteryCapacity +
                ", cameraMP=" + cameraMP +
                ", productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", warranty=" + warranty +
                ", productType='" + productType + '\'' +
                '}';
    }
}
