package service;

import dto.AccessoriesDto;
import dto.ProductDto;

public interface AccessoriesService {

    void add(AccessoriesDto accessoriesDto);
    void update(Long id, AccessoriesDto accessoriesDto);
}
