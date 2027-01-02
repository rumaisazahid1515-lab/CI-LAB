
public class DeliveryService {

    public double calculateCharge(String city) {

        if (city.equalsIgnoreCase("Lahore")) {
            return 150.0; // Incorrect charge
        }

        return 300.0;
    }
}
