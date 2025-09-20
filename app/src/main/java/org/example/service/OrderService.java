package org.example.service;

import org.example.bean.UserConfig;

public class OrderService {
    // Factory Method -- Works as utility methods
    // Factory method need to be called and can't be called by itself like constructor
    // It will take UserService and UserConfig as input
    public static OrderService createInstance(UserService userService, UserConfig userConfig) {
        return null;
    }
}
