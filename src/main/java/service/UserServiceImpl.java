package service;

import dao.UserDao;
import dal.UserDaoImpl;
import dto.UserDto;
import entity.User;

public class UserServiceImpl implements UserService {

    private UserDao userDao = new UserDaoImpl();

    @Override
    public void register(UserDto dto) {

        User existing = userDao.findByUsername(dto.getUsername());
        if (existing != null) {
            System.out.println("Username already exists!");
            return;
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setRole(dto.getRole());

        userDao.save(user);

        System.out.println("User registered successfully!");
    }

    @Override
    public UserDto login(String username, String password) {

        User user = userDao.findByUsername(username);

        if (user == null || !user.getPassword().equals(password)) {
            System.out.println("Invalid credentials!");
            return null;
        }

        UserDto dto = new UserDto();
        dto.setUsername(user.getUsername());
        dto.setRole(user.getRole());

        return dto;
    }
}