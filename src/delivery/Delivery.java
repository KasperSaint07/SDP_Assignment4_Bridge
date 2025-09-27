package delivery;

import transport.Transport;
import region.Region;
import payment.PaymentMethod;
import cargo.CargoType;

public abstract class Delivery {
    protected Transport transport;
    protected Region region;
    protected PaymentMethod payment;
    protected CargoType cargoType;

    public Delivery(Transport transport, Region region, PaymentMethod payment, CargoType cargoType) {
        this.transport = transport;
        this.region = region;
        this.payment = payment;
        this.cargoType = cargoType;
    }

    public abstract void deliver(String cargo, double cost);
}
