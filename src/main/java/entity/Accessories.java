package entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "accessories")
@PrimaryKeyJoinColumn(name = "id")
public class Accessories extends Product {
    @Column(name = "connector_type")
    private String connectorType;
    @Column(name = "ports")
    private Integer portCount;
    @Column(name = "compatibility_with")
    private String compatibleWith;

    public Accessories() {
    }

    public Accessories(String productId, String name, Double price, Integer quantity, Integer warranty, String productType, String productBrand, boolean isDefective, String connectorType, Integer portCount, String compatibleWith) {
        super(productId, name, price, quantity, warranty, productType, productBrand, isDefective);
        this.connectorType = connectorType;
        this.portCount = portCount;
        this.compatibleWith = compatibleWith;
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
        return "Accessories{" +
                "connectorType='" + connectorType + '\'' +
                ", portCount=" + portCount +
                ", compatibleWith='" + compatibleWith + '\'' +
                '}';
    }
}
