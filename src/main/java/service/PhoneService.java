package service;

import dto.PhoneDto;

public interface PhoneService {

    void add(PhoneDto phoneDto);
    void update(String id, PhoneDto phoneDto);
}
