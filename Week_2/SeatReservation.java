import java.util.*;

public class SeatReservation
{
    private int capacity = 50;
    private int availableSeats = 50;

    Scanner sc = new Scanner(System.in);

    void reserveSeat()
    {
        System.out.print("How many seats do you want to reserve? ");
        int seat = sc.nextInt();

        if(seat <= availableSeats)
        {
            availableSeats = availableSeats - seat;
            System.out.println(seat + " Seat Reserved Successfully.");
        }
        else
        {
            System.out.println("Only " + availableSeats + " seats are available.");
            System.out.println(availableSeats + " Seat Reserved Successfully.");
            availableSeats = 0;
        }
    }

    void cancelSeat()
    {
        System.out.print("How many seats do you want to cancel? ");
        int seat = sc.nextInt();

        if(availableSeats + seat <= capacity)
        {
            availableSeats = availableSeats + seat;
            System.out.println("Reservation Cancelled.");
        }
        else
        {
            System.out.println("Invalid Number of Seats.");
        }
    }

    void displaySeats()
    {
        System.out.println("Total Capacity : " + capacity);
        System.out.println("Available Seats : " + availableSeats);
        System.out.println("Reserved Seats : " + (capacity - availableSeats));
    }

    public static void main(String[] args)
    {
        SeatReservation s = new SeatReservation();
        Scanner sc = new Scanner(System.in);

        while(true)
        {
            System.out.println("\n===== Seat Reservation System =====");
            System.out.println("1. Reserve Seat");
            System.out.println("2. Cancel Seat");
            System.out.println("3. Display Seats");
            System.out.println("4. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    s.reserveSeat();
                    break;

                case 2:
                    s.cancelSeat();
                    break;

                case 3:
                    s.displaySeats();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}