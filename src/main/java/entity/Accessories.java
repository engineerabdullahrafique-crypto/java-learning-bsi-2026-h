package entity;


import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "accessories")
@PrimaryKeyJoinColumn(name = "productId")
public class Accessories extends Product {
    private String connectorType;
    private Integer portCount;
    private String compatibleWith;

    public Accessories() {
    }

    public Accessories(String productId, String name, Integer quantity, Integer warranty, String productType, String productBrand, String connectorType, Integer portCount, String compatibleWith) {
        super(productId, name, quantity, warranty, productType, productBrand);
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
