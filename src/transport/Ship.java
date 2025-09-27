package transport;

public class Ship implements Transport {
    public void deliver(String cargo, String region) {
        System.out.println("Delivering " + cargo + " by ship to " + region);
    }
}
