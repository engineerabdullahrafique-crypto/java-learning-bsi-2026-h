package dto;

public class PhoneDto {
    private Double screenSize;
    private Integer batteryCapacity;
    private Integer cameraMP;
    private ProductDto productDto = new ProductDto();;

    public PhoneDto() {
    }

    public PhoneDto(Double screenSize, Integer batteryCapacity, Integer cameraMP, ProductDto productDto) {
        this.screenSize = screenSize;
        this.batteryCapacity = batteryCapacity;
        this.cameraMP = cameraMP;
        this.productDto = productDto;
    }

    public ProductDto getProductDto() {
        return productDto;
    }

    public void setProductDto(ProductDto productDto) {
        this.productDto = productDto;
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
        return "PhoneDto{" +
                "screenSize=" + screenSize +
                ", batteryCapacity=" + batteryCapacity +
                ", cameraMP=" + cameraMP +
                '}';
    }
}
