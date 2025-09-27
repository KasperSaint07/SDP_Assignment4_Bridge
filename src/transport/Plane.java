package transport;

public class Plane implements Transport {
    public void deliver(String cargo, String region) {
        System.out.println("Delivering " + cargo + " by plane to " + region);
    }
}
