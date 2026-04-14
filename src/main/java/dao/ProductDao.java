package dao;

import entity.Product;

import java.util.List;

public interface ProductDao {

    Product findById(Long id);

    List<Product> findByName(String name);

    void deleteById(Long id);

    Product findByProductId(String id);

}
