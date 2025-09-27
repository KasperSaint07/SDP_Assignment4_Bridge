import delivery.*;
import transport.*;
import region.*;
import payment.*;
import cargo.*;

public class Runner {
    public void run() {
        Delivery d1 = new StandardDelivery(new Truck(), new AsiaRegion(), new QrPayment(), new StandardCargo());
        d1.deliver("Electronics", 50000);

        Delivery d2 = new ExpressDelivery(new Ship(), new EuropeRegion(), new CardPayment(), new PerishableCargo());
        d2.deliver("Fresh Fish", 80000);

        Delivery d3 = new OvernightDelivery(new Plane(), new UsaRegion(), new CashPayment(), new DangerousCargo());
        d3.deliver("Chemicals", 150000);
    }
}
