package factory;
import java.util.*;
import model.*;
public class OrderFactory{
    public Order createOrder(String orderid, User user, Restaurant res, ArrayList<MenuItem> item, PaymentStrategy ps, double total,String address){
        return new Order(orderid,user,res,item,ps,total,address);
    }
}