package delivery.service;

import delivery.model.Order;
import java.util.ArrayList;

public class OrderService {

    private ArrayList<Order> orders;
    private int nextId;

    public OrderService() {
        orders = new ArrayList<>();
        nextId = 1;
    }

    public void addOrder(Order order) {
        orders.add(order);
        nextId++;
    }

    public ArrayList<Order> getAllOrders() {
        return orders;
    }

    public int getNextId() {
        return nextId;
    }
}