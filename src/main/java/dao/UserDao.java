package dao;

import entity.User;

public interface UserDao {

    void save(User user);

    User findByUsername(String username);
}