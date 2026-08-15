package Week_2;
import java.util.Scanner;

public class ParkingLot
{
    private int twoWheelers = 0;
    private int fourWheelers = 0;

    private final int twoCap = 5;
    private final int fourCap = 3;

    private static long revenue = 0;

    Scanner sc = new Scanner(System.in);

    void park()
    {
        System.out.print("Enter Vehicle Type (two/four): ");
        String type = sc.next();

        if(type.equals("two"))
        {
            if(twoWheelers < twoCap)
            {
                twoWheelers++;
                revenue = revenue + 20;
                System.out.println("Two Wheeler Parked.");
            }
            else
            {
                System.out.println("Two Wheeler Parking Full.");
            }
        }
        else if(type.equals("four"))
        {
            if(fourWheelers < fourCap)
            {
                fourWheelers++;
                revenue = revenue + 40;
                System.out.println("Four Wheeler Parked.");
            }
            else
            {
                System.out.println("Four Wheeler Parking Full.");
            }
        }
        else
        {
            System.out.println("Invalid Vehicle Type.");
        }
    }

    void leave()
    {
        System.out.print("Enter Vehicle Type (two/four): ");
        String type = sc.next();

        if(type.equals("two"))
        {
            if(twoWheelers > 0)
            {
                twoWheelers--;
                System.out.println("Two Wheeler Left.");
            }
            else
            {
                System.out.println("No Two Wheeler Parked.");
            }
        }
        else if(type.equals("four"))
        {
            if(fourWheelers > 0)
            {
                fourWheelers--;
                System.out.println("No Four Wheeler Parked.");
            }
            else
            {
                fourWheelers--;
                System.out.println("Four Wheeler Left.");
            }
        }
        else
        {
            System.out.println("Invalid Vehicle Type.");
        }
    }

    void display()
    {
        System.out.println("\nParking Status");
        System.out.println("Two Wheelers : " + twoWheelers + "/" + twoCap);
        System.out.println("Four Wheelers : " + fourWheelers + "/" + fourCap);
        System.out.println("Revenue : " + revenue);
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        ParkingLot p = new ParkingLot();

        while(true)
        {
            System.out.println("\n1. Park Vehicle");
            System.out.println("2. Leave Vehicle");
            System.out.println("3. Display Status");
            System.out.println("4. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    p.park();
                    break;

                case 2:
                    p.leave();
                    break;

                case 3:
                    p.display();
                    break;

                case 4:
                    System.out.println("Thank You");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}