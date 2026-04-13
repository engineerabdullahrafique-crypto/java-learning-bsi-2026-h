package service;

import dto.LaptopDto;

public interface LaptopService {

    void add(LaptopDto laptopDto);
    void update(String id, LaptopDto laptopDto);
}
