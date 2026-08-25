public class Passenger {

    // Encapsulation
    private String name;
    private int age;

    // Constructor
    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Apply age-based discount
    public double calculateDiscountedFare(double fare) {

        // Below 5 years - FREE
        if (age < 5) {
            return 0;
        }

        // 5 to 12 years - 50% discount
        else if (age <= 12) {
            return fare * 0.50;
        }

        // 60 years and above - 30% discount
        else if (age >= 60) {
            return fare * 0.70;
        }

        // Normal passenger
        return fare;
    }

    // Return discount information
    public String getDiscountText() {

        if (age < 5) {
            return "FREE";
        }

        else if (age <= 12) {
            return "50% OFF";
        }

        else if (age >= 60) {
            return "30% OFF";
        }

        return "No Discount";
    }
}