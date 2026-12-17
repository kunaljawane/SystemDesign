package manager;

import java.util.*;
import model.*;

public class OrderManager {

    private ArrayList<Order> list = new ArrayList<>();
    private static OrderManager instance;

    private OrderManager() {
    }

    public static OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public void addOrder(Order od) {
        list.add(od);
    }

    public void ListOfOrder() {
        System.out.println(list);
    }

}
