package service;

import dto.PhoneDto;
import dto.ProductDto;

public interface PhoneService {

    void add(PhoneDto phoneDto);
    void update(Long id, PhoneDto phoneDto);
}
