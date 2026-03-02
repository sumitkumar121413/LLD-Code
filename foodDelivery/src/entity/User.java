package entity;

import java.util.List;

public class User {
    String userId;
    String name;
    String address;
    List<Order> orderList;


    public User(String userId, String name, String address, List<Order> orderList) {
        this.userId = userId;
        this.name = name;
        this.address = address;
        this.orderList = orderList;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Order> getOrderList() {
        return orderList;
    }

    public void addOrder(Order order) {
        this.orderList.add(order);
    }
}
