package service;

import dto.LaptopDto;

public interface LaptopService {

    void add(LaptopDto laptopDto);
    void update(Long id, LaptopDto laptopDto);
}
