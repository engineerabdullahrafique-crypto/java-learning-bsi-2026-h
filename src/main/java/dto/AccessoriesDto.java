package dto;

public class AccessoriesDto {
    private String connectorType;
    private Integer portCount;
    private String compatibleWith;
    private ProductDto productDto = new ProductDto();;

    public AccessoriesDto() {}

    public AccessoriesDto(String connectorType, Integer portCount, String compatibleWith, ProductDto productDto) {
        this.connectorType = connectorType;
        this.portCount = portCount;
        this.compatibleWith = compatibleWith;
        this.productDto = productDto;
    }

    public ProductDto getProductDto() {
        return productDto;
    }

    public void setProductDto(ProductDto productDto) {
        this.productDto = productDto;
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

    @Override
    public String toString() {
        return "AccessoriesDto{" +
                "connectorType='" + connectorType + '\'' +
                ", portCount=" + portCount +
                ", compatibleWith='" + compatibleWith + '\'' +
                '}';
    }
}
