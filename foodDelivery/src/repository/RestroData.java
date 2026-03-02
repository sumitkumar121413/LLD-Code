package repository;

import entity.Item;
import entity.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class RestroData {
    private List<Restaurant> restaurantList = new ArrayList<>();

    private static final RestroData restroData = new RestroData();

    private RestroData(){}

    public static RestroData getInstance() {
        return restroData;
    }

    public void addRestaurant(Restaurant r){
        this.restaurantList.add(r);
    }

    public List<Restaurant> getRestaurantList(){
        return restaurantList;
    }

    void addItem(String restroId, Item item){
        for(Restaurant r: restaurantList){
            if(r.getId().equals(restroId)){
                r.addRestroItem(item);
                break;
            }
        }
    }
}
