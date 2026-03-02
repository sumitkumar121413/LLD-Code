package service;

import entity.Order;
import entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    public User createUser(String userId, String name, String address) {
        return new User(userId,name,address,new ArrayList<>());
    }


}
