package transport;

public class Truck implements Transport {
    public void deliver(String cargo, String region) {
        System.out.println("Delivering " + cargo + " by truck to " + region);
    }
}
