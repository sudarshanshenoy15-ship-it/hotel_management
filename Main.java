import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // Create Hotel System
        HotelSystem system =
                new HotelSystem(5, 10);

        // Add Rooms
        system.addRoom(
                new Room(101,
                        "Deluxe",
                        3000));

        system.addRoom(
                new Room(102,
                        "Standard",
                        2000));

        system.addRoom(
                new Room(103,
                        "Suite",
                        5000));

        system.addRoom(
                new Room(104,
                        "Deluxe",
                        3500));

        system.addRoom(
                new Room(105,
                        "Standard",
                        2500));

        // Receptionist
        Receptionist receptionist =
                new Receptionist(
                        501,
                        "Aravind");

        int choice;

        do
        {
            System.out.println(
                    "\n===== HOTEL MANAGEMENT SYSTEM =====");

            System.out.println(
                    "1. Display Available Rooms");

            System.out.println(
                    "2. Book Room");

            System.out.println(
                    "3. Checkout Room");

            System.out.println(
                    "4. Exit");

            System.out.print(
                    "Enter Choice : ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:

                    system.displayAvailableRooms();

                    break;

                case 2:

                    // Show available rooms
                    system.displayAvailableRooms();

                    sc.nextLine();

                    System.out.print(
                            "\nEnter Guest Name : ");

                    String name =
                            sc.nextLine();

                    System.out.print(
                            "Enter Contact : ");

                    String contact =
                            sc.nextLine();

                    // Guest Object
                    Guest guest =
                            new Guest(name,
                                    contact);

                    // Polymorphism
                    guest.displayRole();

                    System.out.print(
                            "\nEnter Room Number (101 - 105) : ");

                    int roomNum =
                            sc.nextInt();

                    System.out.print(
                            "Enter Number Of Days : ");

                    int days =
                            sc.nextInt();

                    // Booking Process
                    system.processBookingRequest(
                            guest,
                            roomNum,
                            days,
                            receptionist);

                    break;

                case 3:

                    System.out.print(
                            "\nEnter Room Number To Checkout : ");

                    int checkoutRoom =
                            sc.nextInt();

                    system.checkoutRoom(
                            checkoutRoom);

                    break;

                case 4:

                    System.out.println(
                            "\nThank You!");

                    break;

                default:

                    System.out.println(
                            "\nInvalid Choice!");
            }

        } while(choice != 4);

        sc.close();
    }
}