
package delivery.model;

import delivery.methods.DeliveryMethod;
import java.util.ArrayList;

public class Order {

    private int id;
    private Client client;
    private String address;
    private ArrayList<OrderItem> items;
    private OrderStatus status;
    private DeliveryMethod deliveryMethod;
    private Courier courier;

    public Order(int id, Client client, String address) {
        this.id = id;
        this.client = client;
        this.address = address;
        this.items = new ArrayList<>();
        this.status = OrderStatus.CREATED;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double getItemsTotal() {
        double total = 0;

        for (OrderItem item : items) {
            total = total + item.getTotalPrice();
        }

        return total;
    }

    public int getId() {
        return id;
    }

    public Client getClient() {
        return client;
    }

    public String getAddress() {
        return address;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public boolean changeStatus(OrderStatus newStatus) {

        if (status == OrderStatus.DELIVERED
                || status == OrderStatus.CANCELLED) {
            return false;
        }

        if (newStatus == OrderStatus.CANCELLED) {
            status = newStatus;
            return true;
        }

        if (status == OrderStatus.CREATED
                && newStatus == OrderStatus.ACCEPTED) {
            status = newStatus;
            return true;
        }

        if (status == OrderStatus.ACCEPTED) {

            if (deliveryMethod == null) {
                return false;
            }

            if (!deliveryMethod.requiresCourier()
                    && newStatus == OrderStatus.READY_FOR_PICKUP) {
                status = newStatus;
                return true;
            }

            if (deliveryMethod.requiresCourier()
                    && newStatus == OrderStatus.IN_DELIVERY
                    && courier != null) {
                status = newStatus;
                return true;
            }
        }

        if (status == OrderStatus.READY_FOR_PICKUP
                && newStatus == OrderStatus.DELIVERED) {
            status = newStatus;
            return true;
        }

        if (status == OrderStatus.IN_DELIVERY
                && newStatus == OrderStatus.DELIVERED) {
            status = newStatus;
            return true;
        }

        return false;
    }

    public void setDeliveryMethod(DeliveryMethod deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
    }

    public double getDeliveryCost() {
        if (deliveryMethod == null) {
            return 0;
        }

        return deliveryMethod.calculateCost();
    }

    public double getTotalCost() {
        return getItemsTotal() + getDeliveryCost();
    }

    public DeliveryMethod getDeliveryMethod() {
        return deliveryMethod;
    }

    public Courier getCourier() {
        return courier;
    }
}
