import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class HotelManagement {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Double", 2000));
        rooms.add(new Room(103, "Deluxe", 3000));

        int choice;

        do {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Bookings");
            System.out.println("4. Cancel Booking");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    viewBookings();
                    break;

                case 4:
                    cancelBooking();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);
    }

    public static void viewRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        for (Room r : rooms) {

            String status = r.isBooked ? "Booked" : "Available";

            System.out.println(
                    "Room No: " + r.roomNumber +
                    " | Type: " + r.roomType +
                    " | Price: ₹" + r.price +
                    " | Status: " + status
            );
        }
    }

    public static void bookRoom() {

        sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Room Number: ");
        int roomNo = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNumber == roomNo) {

                if (!r.isBooked) {

                    r.isBooked = true;

                    Booking booking = new Booking(name, phone, r);

                    bookings.add(booking);

                    saveBookingToFile(booking);

                    System.out.println("\nBooking Successful!");
                    System.out.println("Booking ID: " + booking.bookingId);

                } else {

                    System.out.println("Room Already Booked!");
                }

                return;
            }
        }

        System.out.println("Room Not Found!");
    }

    public static void viewBookings() {

        if (bookings.isEmpty()) {

            System.out.println("No Bookings Available.");
            return;
        }

        System.out.println("\n===== BOOKING DETAILS =====");

        for (Booking b : bookings) {

            System.out.println(
                    "Booking ID: " + b.bookingId +
                    " | Customer: " + b.customerName +
                    " | Phone: " + b.phoneNumber +
                    " | Room: " + b.room.roomNumber +
                    " | Type: " + b.room.roomType +
                    " | Price: ₹" + b.room.price
            );
        }
    }

    public static void cancelBooking() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        for (int i = 0; i < bookings.size(); i++) {

            if (bookings.get(i).bookingId == id) {

                bookings.get(i).room.isBooked = false;

                bookings.remove(i);

                System.out.println("Booking Cancelled Successfully!");
                return;
            }
        }

        System.out.println("Booking ID Not Found!");
    }

    public static void saveBookingToFile(Booking booking) {

        try {

            FileWriter writer = new FileWriter("bookings.txt", true);

            writer.write(
                    booking.bookingId + "," +
                    booking.customerName + "," +
                    booking.phoneNumber + "," +
                    booking.room.roomNumber + "," +
                    booking.room.roomType + "," +
                    booking.room.price + "\n"
            );

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving booking.");
        }
    }
}