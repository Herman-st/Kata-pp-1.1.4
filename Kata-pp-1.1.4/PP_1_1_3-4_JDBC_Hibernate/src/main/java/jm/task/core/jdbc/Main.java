package jm.task.core.jdbc;

import jm.task.core.jdbc.service.UserServiceImpl;
import jm.task.core.jdbc.util.Util;


public class Main {

    public static void main(String[] args) {

        UserServiceImpl userService = new UserServiceImpl();

            userService.createUsersTable();

            userService.saveUser("Ivan", "Smirnov", (byte) 15);
            userService.saveUser("Mark", "Petrov", (byte) 26);
            userService.saveUser("Olga", "Sidorova", (byte) 33);
            userService.saveUser("Andrei", "Ivanov", (byte) 45);


            userService.removeUserById(2);
            userService.getAllUsers();
            userService.cleanUsersTable();
            userService.dropUsersTable();

            Util.closeSessionFactory();

    }
}