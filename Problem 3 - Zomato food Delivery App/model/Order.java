package model;
import java.util.*;

public class Order {

    public String orderid;
    public User user;
    public Restaurant res;
    ArrayList<MenuItem> item;
    PaymentStrategy ps;
    double total;
    String address;

    public Order() {
        user = null;
        res = null;
        item = null;
        ps = null;
        total = 0;
        address=null;
    }

    public Order(String orderid, User user, Restaurant res, ArrayList<MenuItem> item, PaymentStrategy ps, double total,String address) {
        this.orderid = orderid;
        this.user = user;
        this.res = res;
        this.item = item;
        this.ps = ps;
        this.total = total;
        this.address = address;
    }

    public boolean processPayment(){
        if (ps == null) {
            System.out.println("Please choose the payment first");
            return false;
        } else {
            ps.pay();
            return true;
        }
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Restaurant getRes() {
        return res;
    }

    public void setRes(Restaurant res) {
        this.res = res;
    }

    public ArrayList<MenuItem> getItem() {
        return item;
    }

    public void setItem(ArrayList<MenuItem> item) {
        this.item = item;
    }

    public PaymentStrategy getPs() {
        return ps;
    }

    public void setPs(PaymentStrategy ps) {
        this.ps = ps;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getAddress(){
        return address;
    }

    public void setAddress(String address){
        this.address=address;
    }

}
