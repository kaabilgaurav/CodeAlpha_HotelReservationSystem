import java.util.ArrayList;

class Hotel {

    ArrayList<Room> rooms = new ArrayList<>();
    ArrayList<Booking> bookings = new ArrayList<>();

    Hotel() {
        rooms.add(new Room(101, "Standard"));
        rooms.add(new Room(102, "Standard"));
        rooms.add(new Room(201, "Deluxe"));
        rooms.add(new Room(202, "Deluxe"));
        rooms.add(new Room(301, "Suite"));
    }

    void showRooms() {
        System.out.println("\n--- Available Rooms ---");
        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room " + r.roomNumber + " (" + r.category + ")");
            }
        }
    }

    void bookRoom(String name, int roomNumber) {

        for (Room r : rooms) {
            if (r.roomNumber == roomNumber && !r.isBooked) {

                // Fake payment
                System.out.println("Processing payment...");
                System.out.println("Payment successful ✅");

                r.isBooked = true;
                bookings.add(new Booking(name, roomNumber, r.category));

                System.out.println("Room " + roomNumber + " booked for " + name);
                return;
            }
        }

        System.out.println("Room not available ❌");
    }

    void cancelBooking(int roomNumber) {

        for (Room r : rooms) {
            if (r.roomNumber == roomNumber && r.isBooked) {
                r.isBooked = false;

                bookings.removeIf(b -> b.roomNumber == roomNumber);

                System.out.println("Booking cancelled for room " + roomNumber);
                return;
            }
        }

        System.out.println("Booking not found ❌");
    }

    void showBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }

        System.out.println("\n--- Booking Details ---");

        for (Booking b : bookings) {
            System.out.println("Name: " + b.customerName +
                    " | Room: " + b.roomNumber +
                    " | Type: " + b.category);
        }
    }

}
