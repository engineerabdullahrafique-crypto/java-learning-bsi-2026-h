package service;

import dto.AccessoriesDto;

public interface AccessoriesService {

    void add(AccessoriesDto accessoriesDto);
    void update(String idd, AccessoriesDto accessoriesDto);
}
