package manager;
import java.util.*;
import model.Restaurant;

public class RestaurantManager{

//private
    private ArrayList<Restaurant> list = new ArrayList<>();
    private static RestaurantManager intance;
    private RestaurantManager(){
    }

//public 
    public static RestaurantManager getInstane(){
        if(intance==null){
            intance=new RestaurantManager();
        }
        return intance;
    }

    public void addRestaurant(Restaurant res){
        list.add(res);
    }

    public ArrayList<Restaurant> searchByLocation(String loc){
        ArrayList<Restaurant> result = new ArrayList<>();

        for(Restaurant res:list){
            if(res.getLocation().equals(loc)){
                result.add(res);
            }
        }
        return result;
    }
}