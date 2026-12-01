
package delivery.methods;

public class StandardDelivery implements DeliveryMethod {

    @Override
    public String getName() {
        return "Стандартная доставка";
    }

    @Override
    public double calculateCost() {
        return 200;
    }

    @Override
    public int getEstimatedDays() {
        return 3;
    }

    @Override
    public boolean requiresCourier() {
        return true;
    }
}
