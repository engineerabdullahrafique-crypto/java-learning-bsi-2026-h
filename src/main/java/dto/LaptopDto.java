package dto;

public class LaptopDto {
    private Double screenSize;
    private String processor;
    private String ramAndStorage;

    private String productId;
    private String name;
    private Integer quantity;
    private Integer warranty;
    private String productType;

    public LaptopDto() {
    }

    public LaptopDto(Double screenSize, String processor, String ramAndStorage, String productId, String name, Integer quantity, Integer warranty, String productType) {
        this.screenSize = screenSize;
        this.processor = processor;
        this.ramAndStorage = ramAndStorage;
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

    public String getProcessor() {
        return processor;
    }

    public void setProcessor(String processor) {
        this.processor = processor;
    }

    public String getRamAndStorage() {
        return ramAndStorage;
    }

    public void setRamAndStorage(String ramAndStorage) {
        this.ramAndStorage = ramAndStorage;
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
        return "LaptopDto{" +
                "screenSize=" + screenSize +
                ", processor='" + processor + '\'' +
                ", ramAndStorage='" + ramAndStorage + '\'' +
                ", productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", warranty=" + warranty +
                ", productType='" + productType + '\'' +
                '}';
    }
}
