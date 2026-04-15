package service;

import dto.UserDto;

public interface UserService {
    void register(UserDto dto);
    UserDto login(String username, String password);
}