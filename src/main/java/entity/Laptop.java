package entity;


import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "laptops")
@PrimaryKeyJoinColumn(name = "productId")
public class Laptop extends Product {
    private Double screenSize;
    private String processor;
    private String ramAndStorage;

    public Laptop() {
    }

    public Laptop(Double screenSize, String processor, String ramAndStorage) {
        this.screenSize = screenSize;
        this.processor = processor;
        this.ramAndStorage = ramAndStorage;
    }

    public Laptop(String productId, String name, Integer quantity, Integer warranty, String productType, String productBrand, Double screenSize, String processor, String ramAndStorage) {
        super(productId, name, quantity, warranty, productType, productBrand);
        this.screenSize = screenSize;
        this.processor = processor;
        this.ramAndStorage = ramAndStorage;
    }

    public Double getScreenSize(Double screenSize) {
        return this.screenSize;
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
}
