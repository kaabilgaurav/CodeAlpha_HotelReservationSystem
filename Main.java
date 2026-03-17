import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        while (true) {

            System.out.println("\n===== HOTEL SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    hotel.showRooms();
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter room number: ");
                    int room = sc.nextInt();

                    hotel.bookRoom(name, room);
                    break;

                case 3:
                    System.out.print("Enter room number: ");
                    int cancelRoom = sc.nextInt();

                    hotel.cancelBooking(cancelRoom);
                    break;

                case 4:
                    hotel.showBookings();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

}
