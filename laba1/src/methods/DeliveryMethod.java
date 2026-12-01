
package delivery.methods;

public interface DeliveryMethod {

    String getName();

    double calculateCost();

    int getEstimatedDays();

    boolean requiresCourier();
}
