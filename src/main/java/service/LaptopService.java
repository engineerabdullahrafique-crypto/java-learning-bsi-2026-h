package service;

import dto.LaptopDto;
import dto.ProductDto;

public interface LaptopService {

    void add(LaptopDto laptopDto);
    void update(Long id, LaptopDto laptopDto);
}
