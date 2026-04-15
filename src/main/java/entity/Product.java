package entity;


import jakarta.persistence.*;

@Entity
@Table(name = "products")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "product_id", unique = true)
    private String productId;
    @Column(name = "product_name")
    private String name;
    @Column(name = "price")
    private Double price;
    @Column(name = "quantity", nullable = false)
    private Integer quantity;
    @Column(name = "warranty", nullable = false)
    private Integer warranty;
    @Column(name = "product_type")
    private String productType;
    @Column(name = "brand")
    private String productBrand;
    @Column(name = "is_defective")
    private Boolean isDefective;

    public Product() {
    }

    public Product(String productId, String name, Double price, Integer quantity, Integer warranty, String productType, String productBrand, boolean isDefective) {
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

    public boolean isDefective() {
        return isDefective;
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

    public void setDefective(boolean defective) {
        isDefective = defective;
    }

    @Override
    public String toString() {
        return "Product{" +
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
