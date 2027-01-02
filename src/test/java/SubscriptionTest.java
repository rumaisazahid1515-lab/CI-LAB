
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SubscriptionTest {

    @Test
    void testChooseBasicPlan() {

        Subscription subscription = new Subscription();

        // Intentionally incorrect expected result
        assertEquals(
            "Invalid Plan",
            subscription.choosePlan("Basic")
        );
    }
}
