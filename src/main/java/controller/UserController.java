package controller;

import dto.UserDto;
import enums.Role;
import service.UserService;
import service.UserServiceImpl;

import java.util.Scanner;

public class UserController {

    private UserService userService = new UserServiceImpl();
    private Scanner scanner = new Scanner(System.in);

    public void register() {

        UserDto dto = new UserDto();

        System.out.print("Enter username: ");
        dto.setUsername(scanner.nextLine());

        System.out.print("Enter password: ");
        dto.setPassword(scanner.nextLine());

        System.out.print("Enter role (ADMIN/OTHER): ");
        dto.setRole(Role.valueOf(scanner.nextLine().toUpperCase()));

        userService.register(dto);
    }

    public UserDto login() {

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        return userService.login(username, password);
    }
}