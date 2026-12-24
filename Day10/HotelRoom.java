package Day10;

class Booking {
    private String customerName;
    private String roomNumber;
    private String roomType;
    private int numberofDays;
    private int pricePerDay;

    private static int totalBookings = 0;

    public Booking() {
        this.customerName = "";
        this.roomNumber = "";
        this.roomType = "";
        this.numberofDays = 0;
        this.pricePerDay = 0;
    }

    // customerName
    public Booking(String customerName) {
        this.customerName = customerName;
        this.roomNumber = "";
        this.roomType = "";
        this.numberofDays = 0;
        this.pricePerDay = 0;
        Booking.totalBookings++;
    }

    // customerName and roomType
    public Booking(String customerName, String roomType) {
        this.customerName = customerName;
        this.roomNumber = "";
        this.roomType = roomType;
        this.numberofDays = 0;
        this.pricePerDay = 0;
        Booking.totalBookings++;
    }

    // total All Fields
    public Booking(String customerName, String roomNumber, String roomType, int numberofDays, int pricePerDay) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.numberofDays = numberofDays;
        this.pricePerDay = pricePerDay;
        Booking.totalBookings++;
    }

    public int totalRent() {
        return numberofDays * pricePerDay;
    }

    void displayBookingDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Number of Days: " + numberofDays);
        System.out.println("Price per Day: " + pricePerDay);
        System.out.println("Total Rent: " + totalRent());
    }

    void displayTotalBookings() {
        System.out.println("Total Bookings: " + totalBookings);
    }
}

public class HotelRoom {
    public static void main(String[] args) {
        Booking booking1 = new Booking();
        booking1.displayBookingDetails();
        Booking booking2 = new Booking("John Doe");
        booking2.displayBookingDetails();
        Booking booking3 = new Booking("Jane Smith", "Deluxe");
        booking3.displayBookingDetails();
        Booking booking4 = new Booking("Alice Johnson", "101", "Suite", 5, 200);
        booking4.displayBookingDetails();
        booking1.displayTotalBookings();
    }
}
