package service;

import dal.AccessoriesDaoImpl;
import dal.LaptopDaoImpl;
import dal.PhoneDaoImpl;
import dal.ProductDaoImpl;
import dao.AccessoriesDao;
import dao.LaptopDao;
import dao.PhoneDao;
import dao.ProductDao;
import dto.ProductDto;
import entity.Accessories;
import entity.Laptop;
import entity.Phone;
import entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private ProductDao productDao = new ProductDaoImpl();
    private LaptopDao laptopDao = new LaptopDaoImpl();
    private PhoneDao phoneDao = new PhoneDaoImpl();
    private AccessoriesDao accessoriesDao = new AccessoriesDaoImpl();

    @Override
    public ProductDto searchById(Long id) {
        Product product = productDao.findById(id);
        if (product == null) {
            System.out.println("Product not Found");
            return null;
        }
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setQuantity(product.getQuantity());
        productDto.setWarranty(product.getWarranty());
        productDto.setProductType(product.getProductType());
        return productDto;
    }

    @Override
    public List<ProductDto> searchByName(String productName) {

        List<Product> productList = productDao.findByName(productName);

        if (productList == null) {
            System.out.println("Product not found");
            return new ArrayList<>();
        }
        List<ProductDto> productDtoList = new ArrayList<>();

        for (Product product : productList) {
            ProductDto dto = new ProductDto();
            dto.setId(product.getId());
            dto.setProductId(product.getProductId());
            dto.setProductType(product.getProductType());
            dto.setProductBrand(product.getProductBrand());
            dto.setName(product.getName());
            dto.setQuantity(product.getQuantity());
            dto.setWarranty(product.getWarranty());
            productDtoList.add(dto);
        }

        return productDtoList;

    }

    @Override
    public void removeById(Long id) {
        Product product = productDao.findById(id);
        if (product == null) {
            System.out.println("Product Not Found With This " + id + " ID");
            return;
        }
        productDao.deleteById(id);
        System.out.println("Product deleted Successfully");
    }

    @Override
    public ProductDto searchByProductId(String id) {
        Product product = productDao.findByProductId(id);
        if (product == null) {
            return null;
        }
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        return productDto;

    }

    @Override
    public void saveFromCsv(ProductDto productDto) {

        String type = productDto.getProductType();

        if (type.equalsIgnoreCase("LAPTOP")) {

            Laptop laptop = new Laptop();
            laptop.setProductId(productDto.getProductId());
            laptop.setName(productDto.getName());
            laptop.setQuantity(productDto.getQuantity());
            laptop.setWarranty(productDto.getWarranty());
            laptop.setProductType("LAPTOP");

            laptopDao.insert(laptop);

        } else if (type.equalsIgnoreCase("PHONE")) {

            Phone phone = new Phone();
            phone.setProductId(productDto.getProductId());
            phone.setName(productDto.getName());
            phone.setQuantity(productDto.getQuantity());
            phone.setWarranty(productDto.getWarranty());
            phone.setProductType("PHONE");

            phoneDao.insert(phone);

        } else if (type.equalsIgnoreCase("ACCESSORY")) {

            Accessories acc = new Accessories();
            acc.setProductId(productDto.getProductId());
            acc.setName(productDto.getName());
            acc.setQuantity(productDto.getQuantity());
            acc.setWarranty(productDto.getWarranty());
            acc.setProductType("ACCESSORY");

            accessoriesDao.insert(acc);
        }

        System.out.println("Saved: " + productDto.getProductId());
    }
}
