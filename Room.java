class Room
{
    private int roomNumber;
    private String type;
    private boolean isAvailable;
    private double price;

    public Room(int roomNumber,
                String type,
                double price)
    {
        this.roomNumber = roomNumber;
        this.type = type;
        this.price = price;

        isAvailable = true;
    }

    public int getRoomNumber()
    {
        return roomNumber;
    }

    public String getType()
    {
        return type;
    }

    public boolean isAvailable()
    {
        return isAvailable;
    }

    public double getPrice()
    {
        return price;
    }

    public void setAvailable(boolean status)
    {
        isAvailable = status;
    }

    // Method Overloading
    public void displayRoom()
    {
        System.out.println(
                "Room Number : " + roomNumber);

        System.out.println(
                "Type : " + type);

        System.out.println(
                "Price : " + price);
    }

    // Overloaded Method
    public void displayRoom(boolean showStatus)
    {
        displayRoom();

        if(showStatus)
        {
            System.out.println(
                    "Available : " + isAvailable);
        }

        System.out.println();
    }
}