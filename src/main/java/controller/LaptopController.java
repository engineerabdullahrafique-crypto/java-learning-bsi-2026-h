package controller;

import dto.LaptopDto;
import dto.ProductDto;
import service.LaptopService;
import service.LaptopServiceImpl;
import inputvalidation.NumberInputValidation;
import service.ProductService;
import service.ProductServiceImpl;

import java.util.Scanner;

public class LaptopController {
    private LaptopService laptopService = new LaptopServiceImpl();
    private ProductService productService = new ProductServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void addLaptop() {

        LaptopDto laptopDto = new LaptopDto();

        String id;
        while (true) {
            id = ("Enter Product ID (e.g., P001): ");
            ProductDto check = productService.searchByProductId(id);
            if (check == null) {
                break;
            } else {
                System.out.println(id + " already exists! Try a different ID.");
            }
        }

        laptopDto.getProductDto().setProductId(scanner.nextLine());
        System.out.println("Enter Product Name");
        laptopDto.getProductDto().setName(scanner.nextLine());
        Integer quantity = NumberInputValidation.getValidInteger("Enter Product Quantity: ");
        laptopDto.getProductDto().setQuantity(quantity);
        Integer warranty = NumberInputValidation.getValidInteger("Enter Warranty Years: ");
        laptopDto.getProductDto().setWarranty(warranty);
        System.out.println("Enter product brand: ");
        String productBrand = scanner.nextLine();
        laptopDto.getProductDto().setProductType(productBrand);
        laptopDto.getProductDto().setProductType("LAPTOP");
        laptopService.add(laptopDto);

    }

    public void updateLaptop() {

        int id = NumberInputValidation.getValidInt("Enter Product ID to update: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("No product found with this ID!");
            return;
        }

        LaptopDto laptopDto = new LaptopDto();
        laptopDto.getProductDto().setId(productId);
        System.out.println("Enter New Product Name:");
        laptopDto.getProductDto().setName(scanner.nextLine());
        int quantity = NumberInputValidation.getValidInt("Enter New Quantity: ");
        laptopDto.getProductDto().setQuantity(quantity);
        int warranty = NumberInputValidation.getValidInt("Enter New Warranty: ");
        laptopDto.getProductDto().setWarranty(warranty);
        System.out.println("Enter New Brand:");
        laptopDto.getProductDto().setProductBrand(scanner.nextLine());
        laptopDto.getProductDto().setProductType("LAPTOP");
        System.out.println("Enter New Screen Size:");
        laptopDto.setScreenSize(Double.parseDouble(scanner.nextLine()));
        System.out.println("Enter New Processor:");
        laptopDto.setProcessor(scanner.nextLine());
        System.out.println("Enter New RAM & Storage:");
        laptopDto.setRamAndStorage(scanner.nextLine());
        laptopService.update(productId, laptopDto);

        System.out.println("Laptop updated successfully!");
    }
}
