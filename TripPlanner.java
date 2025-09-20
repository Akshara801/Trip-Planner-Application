// File: TripPlanner.java
import java.util.*;

public class TripPlanner {

    // Class to store trip request details
    static class TripRequest {
        String destination;
        int days;
        double budget;
        String[] interests;

        TripRequest(String destination, int days, double budget, String[] interests) {
            this.destination = destination;
            this.days = days;
            this.budget = budget;
            this.interests = interests;
        }
    }

    // Class to store itinerary
    static class Itinerary {
        String destination;
        double budgetUsed;
        List<String> dailyPlan = new ArrayList<>();

        void display() {
            System.out.println("\n--- Trip Itinerary ---");
            System.out.println("Destination: " + destination);
            System.out.println("Estimated Budget Used: $" + budgetUsed);
            for (String plan : dailyPlan) {
                System.out.println(plan);
            }
            System.out.println("----------------------\n");
        }
    }

    // Generate itinerary
    static Itinerary planTrip(TripRequest request) {
        Itinerary itinerary = new Itinerary();
        itinerary.destination = request.destination;

        double dailyBudget = request.budget / request.days;
        itinerary.budgetUsed = 0;

        for (int i = 1; i <= request.days; i++) {
            String plan = "Day " + i + ": Explore ";
            if (request.interests.length > 0) {
                plan += request.interests[i % request.interests.length];
            } else {
                plan += "local attractions";
            }
            plan += " in " + request.destination + " (est. $" + dailyBudget + ")";
            itinerary.dailyPlan.add(plan);
            itinerary.budgetUsed += dailyBudget;
        }
        return itinerary;
    }

    // Simulate booking
    static void bookTrip(TripRequest request) {
        System.out.println("\nBooking Successful (simulated)!");
        System.out.println("Destination: " + request.destination);
        System.out.println("Amount Charged: $" + request.budget + "\n");
    }

    // Replan if disruption
    static void replan(int day) {
        System.out.println("Day " + day + " activity changed due to weather.");
        System.out.println("New activity: Visit indoor museums.\n");
    }

    // Weather simulation
    static void getWeather(String destination) {
        System.out.println("Weather in " + destination + ": Sunny, 28°C (mock data)\n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input trip details
        System.out.print("Enter destination: ");
        String destination = sc.nextLine();

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();

        System.out.print("Enter budget: ");
        double budget = sc.nextDouble();
        sc.nextLine(); // consume leftover newline

        System.out.print("Enter interests (comma separated): ");
        String[] interests = sc.nextLine().split(",");

        TripRequest request = new TripRequest(destination, days, budget, interests);

        // Generate and display itinerary
        Itinerary itinerary = planTrip(request);
        itinerary.display();

        // Simulate booking
        bookTrip(request);

        // Show weather
        getWeather(destination);

        // Example replan
        System.out.print("Enter a day number to replan due to weather: ");
        int day = sc.nextInt();
        replan(day);

        sc.close();
    }
}
