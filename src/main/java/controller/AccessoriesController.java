package controller;

import dto.AccessoriesDto;
import dto.ProductDto;
import inputvalidation.BooleanInputValidation;
import inputvalidation.NumberInputValidation;
import inputvalidation.ProductIdValidation;
import service.*;

import java.util.List;
import java.util.Scanner;

public class AccessoriesController {

    private AccessoriesService accessoriesService = new AccessoriesServiceImpl();
    private ProductService productService = new ProductServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void addAccessory() {

        AccessoriesDto accessoriesDto = new AccessoriesDto();
        String id;
        while (true) {
            id = ProductIdValidation.getValidProductId("Enter Product ID (e.g., P001): ");
            ProductDto check = productService.searchByProductId(id);
            if (check == null) {
                break;
            } else {
                System.out.println(id + " already exists! Try a different Product ID.");
            }
        }

        accessoriesDto.getProductDto().setProductId(id);
        System.out.println("Enter Product Name");
        accessoriesDto.getProductDto().setName(scanner.nextLine());
        Double price = NumberInputValidation.getValidDouble("Enter Price: ");
        accessoriesDto.getProductDto().setPrice(price);
        Boolean status = BooleanInputValidation.getValidBoolean("Enter Defective Status In TRUE/FALSE: ");
        accessoriesDto.getProductDto().setDefective(status);
        Integer quantity = NumberInputValidation.getValidInteger("Enter Product Quantity: ");
        accessoriesDto.getProductDto().setQuantity(quantity);
        Integer warranty = NumberInputValidation.getValidInteger("Enter Warranty Years: ");
        accessoriesDto.getProductDto().setWarranty(warranty);
        System.out.println("Enter product brand: ");
        String productBrand = scanner.nextLine();
        accessoriesDto.getProductDto().setProductBrand(productBrand);
        accessoriesDto.getProductDto().setProductType("Accessory");
        System.out.println("Enter Accessory Connector Type (e.g. USB-C): ");
        String connectorType = scanner.nextLine();
        accessoriesDto.setConnectorType(connectorType);
        int ports = NumberInputValidation.getValidInteger("Enter Accessory Ports (e.g., 5): ");
        accessoriesDto.setConnectorType(connectorType);
        System.out.println("Enter Accessory Compatibility Type (e.g. LAPTOP,PHONE): ");
        String compatibilityWith = scanner.nextLine();
        accessoriesDto.setConnectorType(compatibilityWith);
        accessoriesService.add(accessoriesDto);
    }

    public void updateAccessory() {

        Long id = NumberInputValidation.getValidLong("Enter ID to update the product: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("No product found with this ID!");
            return;
        }

        AccessoriesDto accessoriesDto = new AccessoriesDto();
        System.out.println("Enter New Product Name:");
        accessoriesDto.getProductDto().setName(scanner.nextLine());
        Double price = NumberInputValidation.getValidDouble("Enter Price: ");
        accessoriesDto.getProductDto().setPrice(price);
        Boolean status = BooleanInputValidation.getValidBoolean("Enter Defective Status In TRUE/FALSE: ");
        accessoriesDto.getProductDto().setDefective(status);
        int quantity = NumberInputValidation.getValidInt("Enter New Quantity: ");
        accessoriesDto.getProductDto().setQuantity(quantity);
        int warranty = NumberInputValidation.getValidInt("Enter New Warranty: ");
        accessoriesDto.getProductDto().setWarranty(warranty);
        System.out.println("Enter Accessory Connector Type (e.g. USB-C): ");
        String connectorType = scanner.nextLine();
        accessoriesDto.setConnectorType(connectorType);
        int ports = NumberInputValidation.getValidInteger("Enter New Accessory Ports (e.g., 5): ");
        accessoriesDto.setConnectorType(connectorType);
        System.out.println("Enter New Accessory Compatibility Type (e.g. LAPTOP,PHONE): ");
        String compatibilityWith = scanner.nextLine();
        accessoriesDto.setConnectorType(compatibilityWith);
        accessoriesService.add(accessoriesDto);

        System.out.println("Laptop updated successfully!");
    }

    public void searchAccessoryById() {

        Long id = NumberInputValidation.getValidLong("Enter ID to search: ");
        ProductDto product = productService.searchById(id);
        if (product == null) {
            System.out.println("Accessory not found!");
        } else {
            System.out.println(product);
        }

    }

    public void searchAccessoryByName() {

        System.out.print("Enter Accessory Name: ");
        String name = scanner.nextLine();
        List<ProductDto> productDtoList = productService.searchByName(name);
        if (productDtoList.isEmpty()) {
            System.out.println("No Accessory found!");
        } else {
            for (ProductDto productDto : productDtoList) {
                System.out.println(productDto);
            }
        }

    }

    public void deleteAccessory() {

        Long id = NumberInputValidation.getValidLong("Enter Product ID: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("Accessory not found!");
            return;
        }
        productService.removeById(id);
    }

}
