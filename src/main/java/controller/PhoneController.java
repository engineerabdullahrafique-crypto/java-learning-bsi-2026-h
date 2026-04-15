package controller;

import dto.PhoneDto;
import dto.ProductDto;
import inputvalidation.BooleanInputValidation;
import inputvalidation.NumberInputValidation;
import inputvalidation.ProductIdValidation;
import service.PhoneService;
import service.PhoneServiceImpl;
import service.ProductService;
import service.ProductServiceImpl;

import java.util.List;
import java.util.Scanner;

public class PhoneController {
    private PhoneService phoneService = new PhoneServiceImpl();
    private ProductService productService = new ProductServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void addPhone() {

        PhoneDto phoneDto = new PhoneDto();
        String id;
        while (true) {
            id = ProductIdValidation.getValidProductId("Enter Product ID (e.g., P001): ");
            ProductDto check = productService.searchByProductId(id);
            if (check == null) {
                break;
            } else {
                System.out.println(id + " already exists! Try a different ID.");
            }
        }

        phoneDto.getProductDto().setProductId(id);
        System.out.println("Enter Product Name");
        phoneDto.getProductDto().setName(scanner.nextLine());
        Double price = NumberInputValidation.getValidDouble("Enter Product Price: ");
        phoneDto.getProductDto().setPrice(price);
        Boolean status = BooleanInputValidation.getValidBoolean("Enter Defective Status In TRUE/FALSE: ");
        phoneDto.getProductDto().setDefective(status);
        Integer quantity = NumberInputValidation.getValidInteger("Enter Product Quantity: ");
        phoneDto.getProductDto().setQuantity(quantity);
        Integer warranty = NumberInputValidation.getValidInteger("Enter Warranty Years: ");
        phoneDto.getProductDto().setWarranty(warranty);
        System.out.println("Enter product brand: ");
        String productBrand = scanner.nextLine();
        phoneDto.getProductDto().setProductBrand(productBrand);
        phoneDto.getProductDto().setProductType("PHONE");
        double screenSize = NumberInputValidation.getValidDouble("Enter Screen Size: ");
        phoneDto.setScreenSize(screenSize);
        int batteryCapacity = NumberInputValidation.getValidInt("Enter Battery Capacity (e.g. 5000): ");
        phoneDto.setBatteryCapacity(batteryCapacity);
        int cameraPixels = NumberInputValidation.getValidInt("Enter Camera Mege Pixels (e.g. 50): ");
        phoneDto.setCameraMP(cameraPixels);

        phoneService.add(phoneDto);
    }

    public void updatePhone() {

        Long id = NumberInputValidation.getValidLong("Enter Product ID to update: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("No product found with this ID!");
            return;
        }

        PhoneDto phoneDto = new PhoneDto();
        System.out.println("Enter New Product Name:");
        phoneDto.getProductDto().setName(scanner.nextLine());
        Double price = NumberInputValidation.getValidDouble("Enter New Price: ");
        phoneDto.getProductDto().setPrice(price);
        Boolean status = BooleanInputValidation.getValidBoolean("Enter Defective Status In TRUE/FALSE: ");
        phoneDto.getProductDto().setDefective(status);
        int quantity = NumberInputValidation.getValidInt("Enter New Quantity: ");
        phoneDto.getProductDto().setQuantity(quantity);
        int warranty = NumberInputValidation.getValidInt("Enter New Warranty: ");
        phoneDto.getProductDto().setWarranty(warranty);
        phoneDto.getProductDto().setProductType("LAPTOP");
        double screenSize = NumberInputValidation.getValidDouble("Enter New Screen Size: ");
        phoneDto.setScreenSize(screenSize);
        int batteryCapacity = NumberInputValidation.getValidInt("Enter New Battery Capacity (e.g. 5000): ");
        phoneDto.setBatteryCapacity(batteryCapacity);
        int cameraPixels = NumberInputValidation.getValidInt("Enter New Camera Mege Pixels (e.g. 50): ");
        phoneDto.setCameraMP(cameraPixels);

        System.out.println("Laptop updated successfully!");
    }

    public void searchPhoneById() {

        Long id = NumberInputValidation.getValidLong("Enter ID to search: ");
        ProductDto product = productService.searchById(id);
        if (product == null) {
            System.out.println("Phone not found!");
        } else {
            System.out.println(product);
        }

    }

    public void searchPhoneByName() {

        System.out.print("Enter Phone Name: ");
        String name = scanner.nextLine();
        List<ProductDto> productDtoList = productService.searchByName(name);
        if (productDtoList.isEmpty()) {
            System.out.println("No Phone found!");
        } else {
            for (ProductDto productDto : productDtoList) {
                System.out.println(productDto);
            }
        }

    }

    public void deletePhone() {
        
        Long id = NumberInputValidation.getValidLong("Enter Product ID: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("Phone not found!");
            return;
        }
        productService.removeById(id);
    }
}
