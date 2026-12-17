package model;
import java.util.*;

public class Cart{
    public Restaurant res;
    public ArrayList<MenuItem> list;

    public Cart(){
        res=null;
        list=new ArrayList<>();
    }

    public void addItem(MenuItem item){
        if(res==null){
            System.out.println("Set a restaurant before adding to Cart");
            return;
        }
        list.add(item);
    }

    public int getPrice(){
        int sum=0;
        for(MenuItem it:list){
            sum+=it.getPrice();
        }
        return sum;
    }

    public boolean isEmpty(){
        return list.size()==0;
    }

    public void clear(){
        list.clear();
    }






}