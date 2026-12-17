import java.util.ArrayList;
import java.util.Scanner;

class Room {
    int roomNumber;
    String category;
    double price;
    boolean available;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
        this.available = true;
    }
}

class Reservation {
    int bookingId;
    String customerName;
    Room room;
    int days;
    double totalAmount;

    Reservation(int bookingId, String customerName, Room room, int days) {
        this.bookingId = bookingId;
        this.customerName = customerName;
        this.room = room;
        this.days = days;
        this.totalAmount = room.price * days;
    }
}

public class HotelReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Reservation> reservations = new ArrayList<>();
    static int nextBookingId = 1001;

    static void initializeRooms() {
        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));
        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));
        rooms.add(new Room(301, "Suite", 4000));
        rooms.add(new Room(302, "Suite", 4000));
    }

    static void viewRooms() {
        System.out.println("\n--- ROOM DETAILS ---");

        for (Room room : rooms) {
            System.out.println("Room: " + room.roomNumber
                    + " | Category: " + room.category
                    + " | Price: Rs." + room.price
                    + " | " + (room.available ? "Available" : "Booked"));
        }
    }

    static void searchRooms() {
        System.out.print("Enter room category (Standard/Deluxe/Suite): ");
        String category = sc.nextLine();

        boolean found = false;

        for (Room room : rooms) {
            if (room.category.equalsIgnoreCase(category) && room.available) {
                System.out.println("Room " + room.roomNumber
                        + " | Price: Rs." + room.price);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available rooms found.");
        }
    }

    static void bookRoom() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter room number: ");
        int roomNumber = Integer.parseInt(sc.nextLine());

        System.out.print("Enter number of days: ");
        int days = Integer.parseInt(sc.nextLine());

        if (name.trim().isEmpty() || days <= 0) {
            System.out.println("Invalid booking details.");
            return;
        }

        for (Room room : rooms) {
            if (room.roomNumber == roomNumber && room.available) {

                Reservation booking = new Reservation(
                        nextBookingId++, name, room, days);

                System.out.println("Total Amount: Rs." + booking.totalAmount);
                System.out.print("Confirm simulated payment? (yes/no): ");

                String payment = sc.nextLine();

                if (payment.equalsIgnoreCase("yes")) {
                    room.available = false;
                    reservations.add(booking);

                    System.out.println("Payment successful (simulation).");
                    System.out.println("Booking successful!");
                    System.out.println("Booking ID: " + booking.bookingId);
                } else {
                    System.out.println("Booking cancelled.");
                }
                return;
            }
        }

        System.out.println("Room not found or already booked.");
    }

    static void cancelReservation() {
        System.out.print("Enter booking ID: ");
        int id = Integer.parseInt(sc.nextLine());

        for (Reservation booking : reservations) {
            if (booking.bookingId == id) {
                booking.room.available = true;
                reservations.remove(booking);
                System.out.println("Reservation cancelled successfully.");
                return;
            }
        }

        System.out.println("Booking ID not found.");
    }

    static void viewBookings() {
        System.out.println("\n--- BOOKING DETAILS ---");

        if (reservations.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Reservation booking : reservations) {
            System.out.println("Booking ID: " + booking.bookingId);
            System.out.println("Customer: " + booking.customerName);
            System.out.println("Room: " + booking.room.roomNumber);
            System.out.println("Category: " + booking.room.category);
            System.out.println("Days: " + booking.days);
            System.out.println("Total: Rs." + booking.totalAmount);
            System.out.println("-----------------------");
        }
    }

    public static void main(String[] args) {
        initializeRooms();

        while (true) {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Search Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. Cancel Reservation");
            System.out.println("5. View Booking Details");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: viewRooms(); break;
                    case 2: searchRooms(); break;
                    case 3: bookRoom(); break;
                    case 4: cancelReservation(); break;
                    case 5: viewBookings(); break;
                    case 6:
                        System.out.println("Thank you for using our system!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}