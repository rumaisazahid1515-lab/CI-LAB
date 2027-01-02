public class DeliveryService {

    public double calculateCharge(String city) {

        if (city.equalsIgnoreCase("Lahore")) {
            return 200.0; // Correct charge
        }

        return 300.0;
    }
}
