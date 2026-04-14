package dto;

public class LaptopDto {
    private Double screenSize;
    private String processor;
    private String ramAndStorage;
    private ProductDto productDto = new ProductDto();;

    public LaptopDto() {
    }

    public LaptopDto(Double screenSize, String processor, String ramAndStorage, ProductDto productDto) {
        this.screenSize = screenSize;
        this.processor = processor;
        this.ramAndStorage = ramAndStorage;
        this.productDto = productDto;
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

    public ProductDto getProductDto() {
        return productDto;
    }

    public void setProductDto(ProductDto productDto) {
        this.productDto = productDto;
    }

    @Override
    public String toString() {
        return "LaptopDto{" +
                "screenSize=" + screenSize +
                ", processor='" + processor + '\'' +
                ", ramAndStorage='" + ramAndStorage + '\'' +
                '}';
    }
}
