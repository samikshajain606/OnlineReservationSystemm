import java.util.Scanner;

public class Reservation
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        // LOGIN MODULE
        System.out.println("----- Login Form -----");
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        if(username.equals("admin") && password.equals("1234"))
        {
            System.out.println("\nLogin Successful");

            // RESERVATION MODULE
            System.out.println("\n----- Reservation Form -----");

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Train Number: ");
            int trainNo = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Train Name: ");
            String trainName = sc.nextLine();

            System.out.print("From: ");
            String from = sc.nextLine();

            System.out.print("To: ");
            String to = sc.nextLine();

            System.out.println("\nReservation Successful!");

            // CANCELLATION MODULE
            System.out.println("\n----- Cancellation Form -----");
            System.out.print("Enter PNR Number: ");
            int pnr = sc.nextInt();

            System.out.println("Ticket with PNR " + pnr + " cancelled successfully.");
        }
        else
        {
            System.out.println("Invalid Login!");
        }
    }
}