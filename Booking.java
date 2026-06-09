public class Booking {

    static int counter = 1;

    int bookingId;
    String customerName;
    String phoneNumber;
    Room room;

    public Booking(String customerName, String phoneNumber, Room room) {

        this.bookingId = counter++;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.room = room;
    }
}