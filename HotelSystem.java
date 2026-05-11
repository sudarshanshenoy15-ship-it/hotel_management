class HotelSystem
{
    private Room[] rooms;
    private Booking[] bookings;

    private int roomCount = 0;
    private int bookingCount = 0;

    public HotelSystem(int roomCapacity,
                       int bookingCapacity)
    {
        rooms = new Room[roomCapacity];

        bookings = new Booking[bookingCapacity];
    }

    // Add Room
    public void addRoom(Room room)
    {
        if(roomCount < rooms.length)
        {
            rooms[roomCount] = room;

            roomCount++;
        }
    }

    // Display Available Rooms
    public void displayAvailableRooms()
    {
        System.out.println(
                "\n===== AVAILABLE ROOMS =====");

        boolean available = false;

        for(int i = 0; i < roomCount; i++)
        {
            if(rooms[i].isAvailable())
            {
                rooms[i].displayRoom(true);

                available = true;
            }
        }

        if(!available)
        {
            System.out.println(
                    "No Rooms Available!");
        }
    }

    // Booking Process
    public void processBookingRequest(
            Guest guest,
            int roomNum,
            int days,
            Receptionist receptionist)
    {
        boolean roomFound = false;

        for(int i = 0; i < roomCount; i++)
        {
            if(rooms[i].getRoomNumber()
                    == roomNum)
            {
                roomFound = true;

                // Room already booked
                if(!rooms[i].isAvailable())
                {
                    System.out.println(
                            "\nRoom Already Booked!");

                    return;
                }

                // Create Booking
                Booking booking =
                        new Booking(
                                100 + bookingCount,
                                guest,
                                rooms[i],
                                days
                        );

                // Receptionist confirms
                boolean approved =
                        receptionist.confirmBooking(
                                roomNum);

                if(approved)
                {
                    rooms[i].setAvailable(false);

                    booking.setConfirmed(true);

                    bookings[bookingCount]
                            = booking;

                    bookingCount++;

                    System.out.println(
                            "\nBooking Successful!");

                    booking.displayBooking();
                }

                return;
            }
        }

        // Invalid room number
        if(!roomFound)
        {
            System.out.println(
                    "\nInvalid Room Number!");
        }
    }

    // Checkout Feature
    public void checkoutRoom(int roomNum)
    {
        boolean roomFound = false;

        for(int i = 0; i < roomCount; i++)
        {
            if(rooms[i].getRoomNumber()
                    == roomNum)
            {
                roomFound = true;

                if(rooms[i].isAvailable())
                {
                    System.out.println(
                            "\nRoom is already available.");

                    return;
                }

                rooms[i].setAvailable(true);

                System.out.println(
                        "\nCheckout Successful!");

                System.out.println(
                        "Room " + roomNum +
                        " is now available.");

                return;
            }
        }

        if(!roomFound)
        {
            System.out.println(
                    "\nInvalid Room Number!");
        }
    }
}