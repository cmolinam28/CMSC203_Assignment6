/*
 * Class: CMSC203 
 * Instructor: Grigoriy Grinberg
 * Description: Represents a circus ticket including pricing based on day of week,
 *              customer type, seat location, and quantity. Calculates totals and 
 *              generates summary details for Circus operations.
 * Due Date: 12/08/2025
 * Platform/compiler: Java/Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Name: Corina Molina
 */


public class Ticket {

    // ============================
    // INTERNAL ENUMS
    // ============================

    public enum CustomerType {
        CHILD(0.10),
        STUDENT(0.10),
        ADULT(0.0),
        SENIOR(0.05);

        private final double discount;

        CustomerType(double discount) {
            this.discount = discount;
        }

        public double getDiscount() {
            return discount;
        }
    }

    public enum SeatLocation {
        LOWER,
        T_LEVEL,
        UPPER
    }

    // ============================
    // INSTANCE VARIABLES
    // ============================

    private double basePrice;
    private DayOfWeek day;               // EXTERNAL ENUM
    private CustomerType customerType;   // INTERNAL ENUM
    private SeatLocation seatLocation;   // INTERNAL ENUM
    private int quantity;

    // ============================
    // CONSTRUCTOR
    // ============================

    public Ticket(double basePrice, DayOfWeek day,
                  CustomerType customerType, SeatLocation seatLocation,
                  int quantity) {

        this.basePrice = basePrice;
        this.day = day;
        this.customerType = customerType;
        this.seatLocation = seatLocation;
        this.quantity = quantity;
    }

    // ============================
    // PRICE CALCULATIONS
    // ============================

    public double calculatePricePerTicket() {
        double price = basePrice;

        // Apply day + customer discounts
        price *= (1 - day.getDiscount());
        price *= (1 - customerType.getDiscount());

        // Seat adjustments
        if (seatLocation == SeatLocation.T_LEVEL) {
            price *= 2.0;
        } else if (seatLocation == SeatLocation.UPPER) {
            price *= 0.95; // Extra 5% off
        }

        return price;
    }

    public double calculateTotalPrice() {
        return calculatePricePerTicket() * quantity;
    }

    // ============================
    // SUMMARY OUTPUT
    // ============================

    public String getSummaryLine() {
        return quantity + " " + customerType.name().toLowerCase() +
                String.format(" $%.2f (Day: %s, Day Discount: %d%%, Customer Type Discount: %d%%)",
                        calculateTotalPrice(),
                        day.name(),
                        (int) (day.getDiscount() * 100),
                        (int) (customerType.getDiscount() * 100));
    }

    @Override
    public String toString() {
        return String.format(
                "Ticket [Day=%s, Customer=%s, Seat=%s, Qty=%d, Total=%.2f]",
                day.name(),
                customerType.name(),
                seatLocation.name(),
                quantity,
                calculateTotalPrice());
    }

    public void displayTicketDetails() {
        System.out.println(getSummaryLine());
    }
    
    // ============================
    // GETTERS NEEDED FOR JUNIT
    // ============================

    public DayOfWeek getDay() {
        return day;
    }

    public int getQuantity() {
        return quantity;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public SeatLocation getSeatLocation() {
        return seatLocation;
    }

    public double getBasePrice() {
        return basePrice;
    }
}

