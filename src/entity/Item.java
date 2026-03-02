package entity;

public class Item {
    String id;
    String name;
    double rating;
    double ratingCount = 0;
    boolean availability;
    FoodType foodType;

    public Item(String id, String name, double rating, boolean availability, FoodType foodType) {
        this.id = id;
        this.name = name;
        this.rating = rating;
        this.availability = availability;
        this.foodType = foodType;
    }

    public double addRating(double newRate){
        double d = rating * ratingCount;
        d += newRate;
        ratingCount++;
        rating = (d/ratingCount);
        return rating;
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

    public boolean isAvailability() {
        return availability;
    }

    public void setAvailability(boolean availability) {
        this.availability = availability;
    }

    public FoodType getFoodType() {
        return foodType;
    }

    public void setFoodType(FoodType foodType) {
        this.foodType = foodType;
    }
}
