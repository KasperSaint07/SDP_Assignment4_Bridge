package delivery;

import transport.Transport;
import region.Region;
import payment.PaymentMethod;
import cargo.CargoType;

public class OvernightDelivery extends Delivery {
    public OvernightDelivery(Transport transport, Region region, PaymentMethod payment, CargoType cargoType) {
        super(transport, region, payment, cargoType);
    }

    public void deliver(String cargo, double cost) {
        System.out.print("Overnight delivery (" + cargoType.getDescription() + ") -> ");
        transport.deliver(cargo, region.getName());
        payment.pay(cost);
    }
}
