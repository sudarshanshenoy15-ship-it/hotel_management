class Booking
{
    private int bookingID;

    // Aggregation
    private Guest guest;
    private Room room;

    private int days;
    private boolean isConfirmed;

    public Booking(int bookingID,
                   Guest guest,
                   Room room,
                   int days)
    {
        this.bookingID = bookingID;
        this.guest = guest;
        this.room = room;
        this.days = days;

        isConfirmed = false;
    }

    public void setConfirmed(boolean status)
    {
        isConfirmed = status;
    }

    public double calculateBill()
    {
        return room.getPrice() * days;
    }

    public void displayBooking()
    {
        System.out.println(
                "\n===== BOOKING DETAILS =====");

        System.out.println(
                "Booking ID : " + bookingID);

        System.out.println(
                "Guest Name : " +
                guest.getName());

        System.out.println(
                "Room Number : " +
                room.getRoomNumber());

        System.out.println(
                "Room Type : " +
                room.getType());

        System.out.println(
                "Days : " + days);

        System.out.println(
                "Total Bill : " +
                calculateBill());

        System.out.println(
                "Booking Confirmed : " +
                isConfirmed);
    }
}