class Receptionist extends User
{
    private int employeeID;

    public Receptionist(int employeeID, String name)
    {
        super(name, "Staff Portal");

        this.employeeID = employeeID;
    }

    public void displayRole()
    {
        System.out.println("\nRole : Receptionist");
        System.out.println("Employee ID : " + employeeID);
        System.out.println("Name : " + name);
    }

    public boolean confirmBooking(int roomNum)
    {
        System.out.println(
                "\nReceptionist " + name +
                " confirmed booking for Room " +
                roomNum);

        return true;
    }
}