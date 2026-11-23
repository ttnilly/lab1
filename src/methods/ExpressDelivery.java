
package delivery.methods;

public class ExpressDelivery implements DeliveryMethod {

    @Override
    public String getName() {
        return "Экспресс-доставка";
    }

    @Override
    public double calculateCost() {
        return 400;
    }

    @Override
    public int getEstimatedDays() {
        return 1;
    }

    @Override
    public boolean requiresCourier() {
        return true;
    }
}
