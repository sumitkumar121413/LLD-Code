package entity;

import java.util.List;

public class Order {
    String orderId;
    String userId;
    String restroId;
    List<Item> itemList;
    double billAmount;
    OrderStatus orderStatus;
    Driver driver;

    public Order(String orderId, String userId, String restroId, List<Item> itemList, double billAmount, OrderStatus orderStatus, Driver driver) {
        this.orderId = orderId;
        this.userId = userId;
        this.restroId = restroId;
        this.itemList = itemList;
        this.billAmount = billAmount;
        this.orderStatus = orderStatus;
        this.driver = driver;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getRestroId() {
        return restroId;
    }

    public void setRestroId(String restroId) {
        this.restroId = restroId;
    }

    public List<Item> getItemList() {
        return itemList;
    }

    public void setItemList(List<Item> itemList) {
        this.itemList = itemList;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }
}
