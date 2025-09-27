import java.io.*;
import java.util.*;

class Room implements Serializable {
    int roomNumber;
    String type;
    double pricePerNight;
    boolean isAvailable;

    public Room(int roomNumber, String type, double pricePerNight) {
        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.isAvailable = true; // default available
    }

    @Override
    public String toString() {
        return roomNumber + "\t" + type + "\t" + pricePerNight + "\t" + (isAvailable ? "Available" : "Booked");
    }
}

class Booking implements Serializable {
    String customerName;
    int roomNumber;
    String date;

    public Booking(String customerName, int roomNumber, String date) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.date = date;
    }

    @Override
    public String toString() {
        return customerName + "\t" + roomNumber + "\t" + date;
    }
}

public class HotelReservationSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Room> rooms = new ArrayList<>();
    static List<Booking> bookings = new ArrayList<>();
    static final String ROOM_FILE = "rooms.dat";
    static final String BOOKING_FILE = "bookings.dat";

    public static void main(String[] args) {
        loadFromFile();
        while (true) {
            System.out.println("\n===== Hotel Reservation System =====");
            System.out.println("1. Add Room");
            System.out.println("2. Update Room");
            System.out.println("3. Delete Room");
            System.out.println("4. Search Room");
            System.out.println("5. Display All Rooms");
            System.out.println("6. Book a Room");
            System.out.println("7. Cancel Booking");
            System.out.println("8. Display All Bookings");
            System.out.println("9. Display Available Rooms by Type");
            System.out.println("10. Exit");
            System.out.println("====================================");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addRoom();
                case 2 -> updateRoom();
                case 3 -> deleteRoom();
                case 4 -> searchRoom();
                case 5 -> displayAllRooms();
                case 6 -> bookRoom();
                case 7 -> cancelBooking();
                case 8 -> displayAllBookings();
                case 9 -> displayAvailableRoomsByType();
                case 10 -> {
                    saveToFile();
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    static void addRoom() {
        System.out.print("Enter Room Number: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Room Type (Single/Double/Deluxe): ");
        String type = sc.nextLine();
        System.out.print("Enter Price per Night: ");
        double price = sc.nextDouble();

        rooms.add(new Room(number, type, price));
        System.out.println("Room added successfully!");
    }

    static void updateRoom() {
        System.out.print("Enter Room Number to update: ");
        int number = sc.nextInt();
        sc.nextLine();
        for (Room r : rooms) {
            if (r.roomNumber == number) {
                System.out.print("Enter new Type: ");
                r.type = sc.nextLine();
                System.out.print("Enter new Price per Night: ");
                r.pricePerNight = sc.nextDouble();
                System.out.println("Room updated successfully!");
                return;
            }
        }
        System.out.println("Room not found!");
    }

    static void deleteRoom() {
        System.out.print("Enter Room Number to delete: ");
        int number = sc.nextInt();
        if (rooms.removeIf(r -> r.roomNumber == number)) {
            System.out.println("Room deleted successfully!");
        } else {
            System.out.println("Room not found!");
        }
    }

    static void searchRoom() {
        System.out.print("Enter Room Number to search: ");
        int number = sc.nextInt();
        for (Room r : rooms) {
            if (r.roomNumber == number) {
                System.out.println("RoomNumber\tType\tPrice\tStatus");
                System.out.println(r);
                return;
            }
        }
        System.out.println("Room not found!");
    }

    static void displayAllRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms available!");
            return;
        }
        System.out.println("RoomNumber\tType\tPrice\tStatus");
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    static void bookRoom() {
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Room Number to Book: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Booking Date (dd-mm-yyyy): ");
        String date = sc.nextLine();

        for (Room r : rooms) {
            if (r.roomNumber == number) {
                if (!r.isAvailable) {
                    System.out.println("Room already booked!");
                    return;
                }
                r.isAvailable = false;
                bookings.add(new Booking(name, number, date));
                System.out.println("Room booked successfully!");
                return;
            }
        }
        System.out.println("Room not found!");
    }

    static void cancelBooking() {
        System.out.print("Enter Room Number to Cancel Booking: ");
        int number = sc.nextInt();
        if (bookings.removeIf(b -> b.roomNumber == number)) {
            for (Room r : rooms) {
                if (r.roomNumber == number) {
                    r.isAvailable = true;
                    break;
                }
            }
            System.out.println("Booking cancelled successfully!");
        } else {
            System.out.println("Booking not found!");
        }
    }

    static void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }
        System.out.println("Customer\tRoomNumber\tDate");
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    static void displayAvailableRoomsByType() {
        System.out.print("Enter Room Type to search: ");
        String type = sc.next();
        boolean found = false;
        System.out.println("RoomNumber\tType\tPrice\tStatus");
        for (Room r : rooms) {
            if (r.type.equalsIgnoreCase(type) && r.isAvailable) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No available rooms of this type!");
    }

    static void saveToFile() {
        try (ObjectOutputStream oos1 = new ObjectOutputStream(new FileOutputStream(ROOM_FILE));
             ObjectOutputStream oos2 = new ObjectOutputStream(new FileOutputStream(BOOKING_FILE))) {
            oos1.writeObject(rooms);
            oos2.writeObject(bookings);
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    static void loadFromFile() {
        try (ObjectInputStream ois1 = new ObjectInputStream(new FileInputStream(ROOM_FILE));
             ObjectInputStream ois2 = new ObjectInputStream(new FileInputStream(BOOKING_FILE))) {
            rooms = (ArrayList<Room>) ois1.readObject();
            bookings = (ArrayList<Booking>) ois2.readObject();
        } catch (Exception e) {
            rooms = new ArrayList<>();
            bookings = new ArrayList<>();
        }
    }
}
