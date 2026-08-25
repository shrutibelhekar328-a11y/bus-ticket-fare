 public class BusTicket {

    // Encapsulation
    private String from;
    private String to;
    private double distance;
    private String busType;

    // Constructor
    public BusTicket(String from, String to,
                     double distance, String busType) {

        this.from = from;
        this.to = to;
        this.distance = distance;
        this.busType = busType;
    }

    // Calculate basic fare
    public double calculateBaseFare() {

        double fare;

        // First 5 km = Rs.10
        if (distance <= 5) {
            fare = 10;
        }

        // After 5 km, Rs.5 for every additional 5 km
        else {
            fare = 10 + Math.ceil((distance - 5) / 5) * 5;
        }

        return fare;
    }

    // Calculate fare according to bus type
    public double calculateBusFare() {

        double fare = calculateBaseFare();

        if (busType.equals("Express")) {

            fare = fare * 1.20;
        }

        else if (busType.equals("AC Bus")) {

            fare = fare * 1.50;
        }

        return fare;
    }

    // Getters
    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public double getDistance() {
        return distance;
    }

    public String getBusType() {
        return busType;
    }
}