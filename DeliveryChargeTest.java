
public class DeliveryChargeTest {

    public static void main(String[] args) {

        DeliveryService service = new DeliveryService();

        double actual = service.calculateCharge("Lahore");

        double expected = 200.0;

        if (actual == expected) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
            System.out.println("Expected: " + expected);
            System.out.println("Actual: " + actual);
        }
    }
}
