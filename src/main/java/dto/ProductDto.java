package dto;

public class ProductDto {
    private Long id;
    private String productId;
    private String name;
    private Double price;
    private Integer quantity;
    private Integer warranty;
    private String productType;
    private String productBrand;
    private Boolean isDefective;

    public ProductDto() {
    }

    public ProductDto(Long id, String productId, String name, Double price, Integer quantity, Integer warranty, String productType, String productBrand, Boolean isDefective) {
        this.id = id;
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.warranty = warranty;
        this.productType = productType;
        this.productBrand = productBrand;
        this.isDefective = isDefective;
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

    @Override
    public String toString() {
        return "ProductDto{" +
                "id=" + id +
                ", productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                ", warranty=" + warranty +
                ", productType='" + productType + '\'' +
                ", productBrand='" + productBrand + '\'' +
                ", isDefective=" + isDefective +
                '}';
    }
}
