package service;

import dal.ProductDaoImpl;
import dao.ProductDao;
import dto.ProductDto;
import entity.Product;

public class ProductServiceImpl implements ProductService {

    private ProductDao productDao = new ProductDaoImpl();

    @Override
    public ProductDto searchById(String id) {
        Product product = productDao.findById(id);
        if (product == null) {
            System.out.println("Product not Found");
        }
        ProductDto productDto = new ProductDto();
        productDto.setProductId(product.getProductId());
        productDto.setName(product.getName());
        productDto.setQuantity(product.getQuantity());
        productDto.setWarranty(product.getWarranty());
        productDto.setProductType(product.getProductType());
        return productDto;
    }

    @Override
    public ProductDto searchByName(String productName) {

        Product product = productDao.findByName(productName);

        if (product == null) {
            System.out.println("Product not found");
            return null;
        }

        ProductDto dto = new ProductDto();
        dto.setProductId(product.getProductId());
        dto.setName(product.getName());
        dto.setQuantity(product.getQuantity());
        dto.setWarranty(product.getWarranty());
        dto.setProductType(product.getProductType());

        return dto;
    }

    @Override
    public void removeById(String id) {
        Product product = productDao.findById(id);
        if (product == null) {
            System.out.println("Product Not Found With This " + id + " ID");
            return;
        }
        productDao.deleteById(id);
        System.out.println("Product deleted Successfully");
    }
}
