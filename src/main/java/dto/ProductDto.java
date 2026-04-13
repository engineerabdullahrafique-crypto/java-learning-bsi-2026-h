package dto;

public class ProductDto {
    private String productId;
    private String name;
    private Integer quantity;
    private Integer warranty;
    private String productType;
    private String productBrand;

    public ProductDto(){}

    public ProductDto(String productId, String name, Integer quantity, Integer warranty, String productType, String productBrand) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.warranty = warranty;
        this.productType = productType;
        this.productBrand = productBrand;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setWarranty(Integer warranty) {
        this.warranty = warranty;
    }

    public void setProductType(String productType) {
        this.productType = productType;
    }

    public void setProductBrand(String productBrand) {
        this.productBrand = productBrand;
    }

    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Integer getWarranty() {
        return warranty;
    }

    public String getProductType() {
        return productType;
    }

    public String getProductBrand() {
        return productBrand;
    }

    @Override
    public String toString() {
        return "ProductDto{" +
                "productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", warranty=" + warranty +
                ", productType='" + productType + '\'' +
                ", productBrand='" + productBrand + '\'' +
                '}';
    }
}
