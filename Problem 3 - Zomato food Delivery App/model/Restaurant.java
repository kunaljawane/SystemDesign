package model;
import java.util.*;

public class Restaurant {

    static int nextRestaurant;
    int restaurantId;
    String name;
    String location;
    ArrayList<MenuItem> menu=new ArrayList<>();

    public Restaurant(String name, String location) {
        this.name = name;
        this.location = location;
        this.restaurantId = ++nextRestaurant;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
    }

    public ArrayList<MenuItem> getMenu() {
        return menu;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

}
