class Guest extends User
{
    public Guest(String name, String contact)
    {
        super(name, contact);
    }

    public void displayRole()
    {
        System.out.println("\nRole : Guest");
        System.out.println("Name : " + name);
        System.out.println("Contact : " + contact);
    }

    public void checkAvailability(HotelSystem system)
    {
        System.out.println("\nChecking Available Rooms...");
        system.displayAvailableRooms();
    }
}