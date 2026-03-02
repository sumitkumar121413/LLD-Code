package repository;

import entity.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderData {
    private List<Order> orderList = new ArrayList<>();

    private static OrderData orderData = new OrderData();

    private OrderData(){}

    public static OrderData getInstance(){
        return orderData;
    }

    public void addOrder(Order order){
        orderList.add(order);
    }

    public List<Order> getOrderList(){
        return orderList;
    }

    public List<Order> getRestroOrderList(String restroId){
        List<Order> res = new ArrayList<>();
        for(Order o : orderList){
            if(o.getRestroId().equals(restroId)){
                res.add(o);
            }
        }
        return res;
    }

}
