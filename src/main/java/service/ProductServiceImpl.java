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
import dto.ProductDtoCsv;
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
        productDto.setPrice(productDto.getPrice());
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
            dto.setPrice(product.getPrice());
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
    public void saveFromCsv(ProductDtoCsv productDtoCsv) {

        String type = productDtoCsv.getProductType();

        if (type.equalsIgnoreCase("LAPTOP")) {

            Laptop laptop = new Laptop();
            laptop.setProductId(productDtoCsv.getProductId());
            laptop.setName(productDtoCsv.getName());
            laptop.setPrice(productDtoCsv.getPrice());
            laptop.setDefective(productDtoCsv.getDefective());
            laptop.setQuantity(productDtoCsv.getQuantity());
            laptop.setWarranty(productDtoCsv.getWarranty());
            laptop.setProductBrand(productDtoCsv.getProductBrand());
            laptop.setProductType("LAPTOP");
            laptop.setRamAndStorage(productDtoCsv.getRamAndStorage());
            laptop.setProcessor(productDtoCsv.getProcessor());
            laptop.setScreenSize(productDtoCsv.getScreenSizeLaptop());
            laptopDao.insert(laptop);

        } else if (type.equalsIgnoreCase("PHONE")) {

            Phone phone = new Phone();
            phone.setProductId(productDtoCsv.getProductId());
            phone.setName(productDtoCsv.getName());
            phone.setPrice(productDtoCsv.getPrice());
            phone.setDefective(productDtoCsv.getDefective());
            phone.setQuantity(productDtoCsv.getQuantity());
            phone.setWarranty(productDtoCsv.getWarranty());
            phone.setProductType(productDtoCsv.getProductType());
            phone.setProductBrand(productDtoCsv.getProductBrand());
            phone.setProductType("PHONE");
            phone.setCameraMP(productDtoCsv.getCameraMP());
            phone.setBatteryCapacity(productDtoCsv.getBatteryCapacity());
            phone.setScreenSize(productDtoCsv.getScreenSizeMobile());
            phoneDao.insert(phone);

        } else if (type.equalsIgnoreCase("ACCESSORY")) {

            Accessories accessories = new Accessories();
            accessories.setProductId(productDtoCsv.getProductId());
            accessories.setName(productDtoCsv.getName());
            accessories.setPrice(productDtoCsv.getPrice());
            accessories.setDefective(productDtoCsv.getDefective());
            accessories.setQuantity(productDtoCsv.getQuantity());
            accessories.setWarranty(productDtoCsv.getWarranty());
            accessories.setProductType(productDtoCsv.getProductType());
            accessories.setProductBrand(productDtoCsv.getProductBrand());
            accessories.setProductType("ACCESSORY");
            accessories.setConnectorType(productDtoCsv.getConnectorType());
            accessories.setPortCount(productDtoCsv.getPortCount());
            accessories.setCompatibleWith(productDtoCsv.getCompatibleWith());
            accessoriesDao.insert(accessories);

        }

        System.out.println("Saved: " + productDtoCsv.getProductId());
    }
}
