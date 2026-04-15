package entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "laptops")
@PrimaryKeyJoinColumn(name = "id")
public class Laptop extends Product {
    @Column(name = "screen_size")
    private Double screenSize;
    @Column(name = "processor")
    private String processor;
    @Column(name = "ram_and_storage")
    private String ramAndStorage;

    public Laptop() {
    }

    public Laptop(String productId, String name, Double price, Integer quantity, Integer warranty, String productType, String productBrand, boolean isDefective, Double screenSize, String processor, String ramAndStorage) {
        super(productId, name, price, quantity, warranty, productType, productBrand, isDefective);
        this.screenSize = screenSize;
        this.processor = processor;
        this.ramAndStorage = ramAndStorage;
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

    @Override
    public String toString() {
        return "Laptop{" +
                "screenSize=" + screenSize +
                ", processor='" + processor + '\'' +
                ", ramAndStorage='" + ramAndStorage + '\'' +
                '}';
    }
}
