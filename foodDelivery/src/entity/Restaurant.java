package entity;

import java.util.List;

public class Restaurant {
    String id;
    String name;
    String address;
    double rating = 0.0;
    boolean opeartionStatus;  // open/closed
    List<Item> restroItems;

    public Restaurant(String id, String name, String address, double rating, boolean opeartionStatus, List<Item> restroItems) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.rating = rating;
        this.opeartionStatus = opeartionStatus;
        this.restroItems = restroItems;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isOpeartionStatus() {
        return opeartionStatus;
    }

    public void setOpeartionStatus(boolean opeartionStatus) {
        this.opeartionStatus = opeartionStatus;
    }

    public List<Item> getRestroItems() {
        return restroItems;
    }

    public void addRestroItem(Item restroItem) {
        restroItems.add(restroItem);
    }
}
