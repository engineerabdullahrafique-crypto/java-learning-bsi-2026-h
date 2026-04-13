package dto;

public class AccessoriesDto {
    private String connectorType;
    private Integer portCount;
    private String compatibleWith;

    private String productId;
    private String name;
    private Integer quantity;
    private Integer warranty;
    private String productType;

    public AccessoriesDto() {
    }

    public AccessoriesDto(String connectorType, Integer portCount, String compatibleWith, String productId, String name, Integer quantity, Integer warranty, String productType) {
        this.connectorType = connectorType;
        this.portCount = portCount;
        this.compatibleWith = compatibleWith;
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.warranty = warranty;
        this.productType = productType;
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
        return "AccessoriesDto{" +
                "connectorType='" + connectorType + '\'' +
                ", portCount=" + portCount +
                ", compatibleWith='" + compatibleWith + '\'' +
                ", productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", warranty=" + warranty +
                ", productType='" + productType + '\'' +
                '}';
    }
}
