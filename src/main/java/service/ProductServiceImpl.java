package service;

import dal.ProductDaoImpl;
import dao.ProductDao;
import dto.ProductDto;
import entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {

    private ProductDao productDao = new ProductDaoImpl();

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
            dto.setProductId(product.getProductId());
            dto.setName(product.getName());
            dto.setQuantity(product.getQuantity());
            dto.setWarranty(product.getWarranty());
            dto.setProductType(product.getProductType());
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
}
