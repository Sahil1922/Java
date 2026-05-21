import java.util.Scanner;

class FlightBookingSystem
{
    private boolean[][] seatsData;

    public FlightBookingSystem()
    {
        seatsData = new boolean[2][];

        seatsData[0] = new boolean[5];   // First Class
        seatsData[1] = new boolean[10];  // Economy Class
    }

    // Book First Class Seat
    public boolean reserveFirstClass()
    {
        for(int index = 0; index < 5; index++)
        {
            if(!seatsData[0][index])
            {
                seatsData[0][index] = true;

                displayTicket("First Class", "F" + (index + 1));

                return true;
            }
        }

        return false;
    }

    // Book Economy Seat
    public boolean reserveEconomy()
    {
        for(int index = 0; index < 10; index++)
        {
            if(!seatsData[1][index])
            {
                seatsData[1][index] = true;

                displayTicket("Economy Class", "E" + (index + 1));

                return true;
            }
        }

        return false;
    }

    // Print Boarding Pass
    public void displayTicket(String category, String seatCode)
    {
        System.out.println();
        System.out.println("===== Boarding Pass =====");
        System.out.println("Class Type : " + category);
        System.out.println("Seat No    : " + seatCode);
        System.out.println("=========================");
    }

    // Check if all seats are booked
    public boolean isFlightFull()
    {
        for(int row = 0; row < 2; row++)
        {
            for(int col = 0; col < 10; col++)
            {
                if(row == 0 && col >= 5)
                {
                    continue;
                }

                if(!seatsData[row][col])
                {
                    return false;
                }
            }
        }

        return true;
    }
}

public class FlightBooking
{
    public static void main(String[] args)
    {
        FlightBookingSystem bookingObj = new FlightBookingSystem();

        Scanner input = new Scanner(System.in);

        while(!bookingObj.isFlightFull())
        {
            System.out.println();
            System.out.println("====== Airline Reservation Menu ======");
            System.out.println("Press 1 for First Class");
            System.out.println("Press 2 for Economy Class");

            int userChoice = input.nextInt();

            // First Class Booking
            if(userChoice == 1)
            {
                if(!bookingObj.reserveFirstClass())
                {
                    System.out.println("First Class is full.");
                    System.out.println("Do you want Economy Class instead?");
                    System.out.println("Enter 1 for YES, any other number for NO");

                    int option = input.nextInt();

                    if(option == 1)
                    {
                        if(!bookingObj.reserveEconomy())
                        {
                            System.out.println("Economy Class is also full.");
                            System.out.println("Next flight available after 3 hours.");

                            return;
                        }
                    }
                    else
                    {
                        System.out.println("Next flight available after 3 hours.");

                        return;
                    }
                }
            }

            // Economy Booking
            else if(userChoice == 2)
            {
                if(!bookingObj.reserveEconomy())
                {
                    System.out.println("Economy Class is full.");
                    System.out.println("Do you want First Class instead?");
                    System.out.println("Enter 1 for YES, any other number for NO");

                    int option = input.nextInt();

                    if(option == 1)
                    {
                        if(!bookingObj.reserveFirstClass())
                        {
                            System.out.println("First Class is also full.");
                            System.out.println("Next flight available after 3 hours.");

                            return;
                        }
                    }
                    else
                    {
                        System.out.println("Next flight available after 3 hours.");

                        return;
                    }
                }
            }

            else
            {
                System.out.println("Invalid choice! Please enter 1 or 2.");
            }
        }

        System.out.println();
        System.out.println("All seats are booked.");
    }
}