package service;

import dto.ProductDto;
import dto.ProductDtoCsv;
import entity.Product;

import java.util.List;

public interface ProductService {

    ProductDto searchById(Long id);

    List<ProductDto> searchByName(String productName);

    void removeById(Long id);

    ProductDto searchByProductId(String id);

    void saveFromCsv(ProductDtoCsv productDtoCsv);

}
