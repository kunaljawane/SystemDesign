
import factory.*;
import java.util.ArrayList;
import manager.*;
import model.*;

public class Main {

    public static void main(String[] args) {

        // 1. Create Restaurant
        Restaurant foodoo = new Restaurant("Foodoo", "Wakad");

        RestaurantManager restaurantManager = RestaurantManager.getInstane();
        restaurantManager.addRestaurant(foodoo);

        // 2. Add Menu Items
        MenuItem vadaPav = new MenuItem(1, "Vada Pav", 20);
        MenuItem misalPav = new MenuItem(2, "Misal Pav", 80);
        MenuItem tea = new MenuItem(3, "Tea", 15);

        foodoo.addMenuItem(vadaPav);
        foodoo.addMenuItem(misalPav);
        foodoo.addMenuItem(tea);

        // 3. Create User
        Cart cart = new Cart();
        cart.res = foodoo;

        User user = new User(1, "Dudu", "Wakad", cart);

        // 4. Add Items to Cart
        cart.addItem(vadaPav);
        cart.addItem(misalPav);
        cart.addItem(tea);

        System.out.println("Cart Total: " + cart.getPrice());

        // 5. Select Payment Strategy
        PaymentStrategy payment = new PaymentStrategy();

        // 6. Create Order using Factory Pattern
        OrderFactory orderFactory = new OrderFactory();

        ArrayList<MenuItem> orderedItems = new ArrayList<>(cart.list);

        Order order = orderFactory.createOrder(
            "ORD101",
            user,
            foodoo,
            orderedItems,
            payment,
            cart.getPrice(),
            user.getAddress()
        );

        // 7. Process Payment
        if (order.processPayment()) {

            // 8. Store Order using Singleton
            OrderManager orderManager = OrderManager.getInstance();
            orderManager.addOrder(order);

            System.out.println("\nOrder Placed Successfully!");
            System.out.println("Order ID: " + order.getOrderid());
            System.out.println("Customer: " + order.getUser().getName());
            System.out.println("Restaurant: " + order.getRes().getName());
            System.out.println("Delivery Address: " + order.getAddress());
            System.out.println("Total Amount: " + order.getTotal());

            // 9. Clear Cart
            cart.clear();
        }
    }
}
