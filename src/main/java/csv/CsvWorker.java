package csv;

import dto.*;
import service.*;

public class CsvWorker implements Runnable {

    private String[] data;
    private LaptopService laptopService;
    private PhoneService phoneService;
    private AccessoriesService accessoriesService;

    public CsvWorker(String[] data,
                     LaptopService laptopService,
                     PhoneService phoneService,
                     AccessoriesService accessoriesService) {
        this.data = data;
        this.laptopService = laptopService;
        this.phoneService = phoneService;
        this.accessoriesService = accessoriesService;
    }

    @Override
    public void run() {

        try {

            String productType = data[6];

            // ✅ COMMON PRODUCT
            ProductDto productDto = new ProductDto();
            productDto.setProductId(data[0]);
            productDto.setName(data[1]);
            productDto.setProductBrand(data[2]);
            productDto.setQuantity(Integer.parseInt(data[4]));
            productDto.setWarranty(Integer.parseInt(data[5]));
            productDto.setProductType(productType);

            switch (productType) {

                case "LAPTOP":
                    LaptopDto laptop = new LaptopDto();
                    laptop.setProductDto(productDto);

                    laptop.setScreenSize(Double.parseDouble(data[7]));
                    laptop.setProcessor(data[8]);
                    laptop.setRamAndStorage(data[9]);

                    laptopService.add(laptop);
                    break;

                case "PHONE":
                    PhoneDto phone = new PhoneDto();
                    phone.setProductDto(productDto);

                    phone.setScreenSize(Double.parseDouble(data[7]));
                    phone.setBatteryCapacity(Integer.parseInt(data[10]));
                    phone.setCameraMP(Integer.parseInt(data[11]));

                    phoneService.add(phone);
                    break;

                case "ACCESSORY":
                    AccessoriesDto acc = new AccessoriesDto();
                    acc.setProductDto(productDto);

                    acc.setConnectorType(data[12]);
                    acc.setPortCount(Integer.parseInt(data[13]));
                    acc.setCompatibleWith(data[14]);

                    accessoriesService.add(acc);
                    break;

                default:
                    System.out.println("Unknown product type: " + productType);
            }

        } catch (Exception e) {
            System.out.println("Error processing row: " + data[0]);
        }
    }
}