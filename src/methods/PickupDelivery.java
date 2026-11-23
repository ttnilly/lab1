
package delivery.methods;

public class PickupDelivery implements DeliveryMethod {

    @Override
    public String getName() {
        return "Самовывоз";
    }

    @Override
    public double calculateCost() {
        return 0;
    }

    @Override
    public int getEstimatedDays() {
        return 0;
    }

    @Override
    public boolean requiresCourier() {
        return false;
    }
}
