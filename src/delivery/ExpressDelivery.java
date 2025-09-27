package delivery;

import transport.Transport;
import region.Region;
import payment.PaymentMethod;
import cargo.CargoType;

public class ExpressDelivery extends Delivery {
    public ExpressDelivery(Transport transport, Region region, PaymentMethod payment, CargoType cargoType) {
        super(transport, region, payment, cargoType);
    }

    public void deliver(String cargo, double cost) {
        System.out.print("Express delivery (" + cargoType.getDescription() + ") -> ");
        transport.deliver(cargo, region.getName());
        payment.pay(cost);
    }
}
