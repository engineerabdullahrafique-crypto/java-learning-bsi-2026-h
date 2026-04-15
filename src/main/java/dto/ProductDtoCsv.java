package dto;

public class ProductDtoCsv {
    private Long id;
    private String productId;
    private String name;
    private Integer quantity;
    private Integer warranty;
    private String productType;
    private String productBrand;
    private Double price;
    private Boolean isDefective;

    //
    private Double screenSizeMobile;
    private Integer batteryCapacity;
    private Integer cameraMP;
    //
    private Double screenSizeLaptop;
    private String processor;
    private String ramAndStorage;
    //
    private String connectorType;
    private Integer portCount;
    private String compatibleWith;

    public ProductDtoCsv(){}

    public ProductDtoCsv(Long id, String productId, String name, Integer quantity, Integer warranty, String productType, String productBrand, Double price, Boolean isDefective, Double screenSizeMobile, Integer batteryCapacity, Integer cameraMP, Double screenSizeLaptop, String processor, String ramAndStorage, String connectorType, Integer portCount, String compatibleWith) {
        this.id = id;
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.warranty = warranty;
        this.productType = productType;
        this.productBrand = productBrand;
        this.price = price;
        this.isDefective = isDefective;
        this.screenSizeMobile = screenSizeMobile;
        this.batteryCapacity = batteryCapacity;
        this.cameraMP = cameraMP;
        this.screenSizeLaptop = screenSizeLaptop;
        this.processor = processor;
        this.ramAndStorage = ramAndStorage;
        this.connectorType = connectorType;
        this.portCount = portCount;
        this.compatibleWith = compatibleWith;
    }

    public Boolean getDefective() {
        return isDefective;
    }

    public void setDefective(Boolean defective) {
        isDefective = defective;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getProductBrand() {
        return productBrand;
    }

    public void setProductBrand(String productBrand) {
        this.productBrand = productBrand;
    }

    public Double getScreenSizeMobile() {
        return screenSizeMobile;
    }

    public void setScreenSizeMobile(Double screenSizeMobile) {
        this.screenSizeMobile = screenSizeMobile;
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

    public Double getScreenSizeLaptop() {
        return screenSizeLaptop;
    }

    public void setScreenSizeLaptop(Double screenSizeLaptop) {
        this.screenSizeLaptop = screenSizeLaptop;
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

    public String getConnectorType() {
        return connectorType;
    }

    public void setConnectorType(String connectorType) {
        this.connectorType = connectorType;
    }

    public Integer getPortCount() {
        return portCount;
    }

    public void setPortCount(Integer portCount) {
        this.portCount = portCount;
    }

    public String getCompatibleWith() {
        return compatibleWith;
    }

    public void setCompatibleWith(String compatibleWith) {
        this.compatibleWith = compatibleWith;
    }
}
