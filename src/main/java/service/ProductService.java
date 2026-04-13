package service;

import dto.ProductDto;
import entity.Product;

public interface ProductService {

    ProductDto searchById(String id);

    ProductDto searchByName(String productName);

    void removeById(String id);
}
