package service;

import dto.PhoneDto;

public interface PhoneService {

    void add(PhoneDto phoneDto);
    void update(Long id, PhoneDto phoneDto);
}
