package service;

import entity.FoodType;
import entity.Item;
import entity.Restaurant;
import repository.OrderData;
import repository.RestroData;

import java.util.ArrayList;
import java.util.List;

public class RestaurantService {
    private RestroData restroData = RestroData.getInstance();
    private OrderData orderData = OrderData.getInstance();

    public List<Item> getRestroItems(String restroId){
        for(Restaurant r:restroData.getRestaurantList()){
            if(r.getId().equals(restroId)) return r.getRestroItems();
        }
        return new ArrayList<>();
    }

    public void addRestaurant(){}

    public void addItem(String restroId){

    }

    public List<Restaurant> getRestroList(){
        return restroData.getRestaurantList();
    }





}
