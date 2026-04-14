package dao;

import entity.Product;

public interface ProductDao {

    Product findById(String id);

    Product findByName(String name);

    void deleteById(String id);
}
