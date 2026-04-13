package entity;


import jakarta.persistence.*;

@Entity
@Table(name = "products")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Product {
    @Id
    private String productId;
    private String name;
    private Integer quantity;
    private Integer warranty;
    private String productType;
    private String productBrand;

    public Product(){}

    public Product(String productId, String name, Integer quantity, Integer warranty, String productType, String productBrand) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.warranty = warranty;
        this.productType = productType;
        this.productBrand = productBrand;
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
        return "Product{" +
                "productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", quantity=" + quantity +
                ", warranty=" + warranty +
                ", productType='" + productType + '\'' +
                ", productBrand='" + productBrand + '\'' +
                '}';
    }
}
