package service;

import dal.LaptopDaoImpl;
import dao.LaptopDao;
import dto.LaptopDto;
import dto.ProductDto;
import entity.Laptop;
import entity.Product;

public class LaptopServiceImpl implements LaptopService {
    private LaptopDao laptopDao = new LaptopDaoImpl();
    private ProductService productService = new ProductServiceImpl();

    @Override
    public void add(LaptopDto laptopDto) {

        Laptop laptop = new Laptop();
        laptop.setScreenSize(laptopDto.getScreenSize());
        laptop.setRamAndStorage(laptopDto.getRamAndStorage());
        laptop.setProcessor(laptopDto.getProcessor());
        ProductDto productDto = laptopDto.getProductDto();
        laptop.setName(productDto.getName());
        laptop.setProductBrand(productDto.getProductBrand());
        laptop.setQuantity(productDto.getQuantity());
        laptop.setWarranty(productDto.getWarranty());
        laptop.setQuantity(productDto.getQuantity());

        laptopDao.insert(laptop);
    }

    @Override
    public void update(String id, LaptopDto laptopDto) {
        ProductDto check = productService.searchById(id);
        if (check == null) {
            System.out.println("No product found with this Id: " + id);
            return;
        }
        Laptop laptop = new Laptop();
        ProductDto productDto = laptopDto.getProductDto();
        laptop.setName(productDto.getName());
        laptop.setProductBrand(productDto.getProductBrand());
        laptop.setQuantity(productDto.getQuantity());
        laptop.setWarranty(productDto.getWarranty());

        laptop.setProcessor(laptopDto.getProcessor());
        laptop.setRamAndStorage(laptopDto.getRamAndStorage());
        laptop.setScreenSize(laptopDto.getScreenSize());

        laptopDao.update(laptop);

    }


}
