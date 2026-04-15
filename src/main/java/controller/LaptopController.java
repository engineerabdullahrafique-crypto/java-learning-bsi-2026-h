package controller;

import dto.LaptopDto;
import dto.ProductDto;
import inputvalidation.BooleanInputValidation;
import inputvalidation.ProductIdValidation;
import service.LaptopService;
import service.LaptopServiceImpl;
import inputvalidation.NumberInputValidation;
import service.ProductService;
import service.ProductServiceImpl;

import java.util.List;
import java.util.Scanner;

public class LaptopController {
    private LaptopService laptopService = new LaptopServiceImpl();
    private ProductService productService = new ProductServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void addLaptop() {

        LaptopDto laptopDto = new LaptopDto();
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

        laptopDto.getProductDto().setProductId(id);
        System.out.println("Enter Product Name");
        laptopDto.getProductDto().setName(scanner.nextLine());
        Double pricce = NumberInputValidation.getValidDouble("Enter Price: ");
        laptopDto.getProductDto().setPrice(pricce);
        Boolean status = BooleanInputValidation.getValidBoolean("Enter Defective Status In TRUE/FALSE: ");
        laptopDto.getProductDto().setDefective(status);
        Integer quantity = NumberInputValidation.getValidInteger("Enter Product Quantity: ");
        laptopDto.getProductDto().setQuantity(quantity);
        Integer warranty = NumberInputValidation.getValidInteger("Enter Warranty Years: ");
        laptopDto.getProductDto().setWarranty(warranty);
        System.out.println("Enter product brand: ");
        String productBrand = scanner.nextLine();
        laptopDto.getProductDto().setProductBrand(productBrand);
        laptopDto.getProductDto().setProductType("LAPTOP");
        System.out.println("Enter Laptop Processor Specs (e.g. intel i5-3402): ");
        String prcoessor = scanner.nextLine();
        laptopDto.setProcessor(prcoessor);
        System.out.println("Enter Ram and Storage (e.g., 8gb/512gb): ");
        String ramAndStorage = scanner.nextLine();
        laptopDto.setRamAndStorage(ramAndStorage);
        double screensize = NumberInputValidation.getValidDouble("Screen Size (e.g. 14.5): ");
        laptopDto.setScreenSize(screensize);

        laptopService.add(laptopDto);

    }

    public void updateLaptop() {

        Long id = NumberInputValidation.getValidLong("Enter Product ID to update: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("No product found with this ID!");
            return;
        }

        LaptopDto laptopDto = new LaptopDto();
        System.out.println("Enter New Product Name:");
        laptopDto.getProductDto().setName(scanner.nextLine());
        Double pricce = NumberInputValidation.getValidDouble("Enter New Price: ");
        laptopDto.getProductDto().setPrice(pricce);
        Boolean status = BooleanInputValidation.getValidBoolean("Enter Defective Status In TRUE/FALSE: ");
        laptopDto.getProductDto().setDefective(status);
        int quantity = NumberInputValidation.getValidInt("Enter New Quantity: ");
        laptopDto.getProductDto().setQuantity(quantity);
        int warranty = NumberInputValidation.getValidInt("Enter New Warranty: ");
        laptopDto.getProductDto().setWarranty(warranty);
        laptopDto.getProductDto().setProductType("LAPTOP");
        System.out.println("Enter New Screen Size:");
        laptopDto.setScreenSize(Double.parseDouble(scanner.nextLine()));
        System.out.println("Enter New Processor:");
        laptopDto.setProcessor(scanner.nextLine());
        System.out.println("Enter New RAM & Storage:");
        laptopDto.setRamAndStorage(scanner.nextLine());
        laptopService.update(id, laptopDto);

        System.out.println("Laptop updated successfully!");
    }

    public void searchLaptopById() {

        Long id = NumberInputValidation.getValidLong("Enter ID to search: ");
        ProductDto product = productService.searchById(id);
        if (product == null) {
            System.out.println("Laptop not found!");
        } else {
            System.out.println(product);
        }

    }

    public void searchLaptopByName() {

        System.out.print("Enter Laptop Name: ");
        String name = scanner.nextLine();
        List<ProductDto> productDtoList = productService.searchByName(name);
        if (productDtoList.isEmpty()) {
            System.out.println("No laptops found!");
        } else {
            for (ProductDto productDto : productDtoList) {
                System.out.println(productDto);
            }
        }

    }

    public void deleteLaptop() {

        Long id = NumberInputValidation.getValidLong("Enter Product ID: ");
        ProductDto existing = productService.searchById(id);
        if (existing == null) {
            System.out.println("Laptop not found!");
            return;
        }
        productService.removeById(id);
    }
}
