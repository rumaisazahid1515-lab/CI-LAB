
public class Subscription {

    public String choosePlan(String plan) {

        if (plan == null) {
            return "Invalid Plan";
        }

        if (plan.equalsIgnoreCase("Basic") ||
            plan.equalsIgnoreCase("Standard") ||
            plan.equalsIgnoreCase("Premium")) {

            return "Plan selected: " + plan;
        }

        return "Invalid Plan";
    }
}
