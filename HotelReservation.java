import java.util.Scanner;
class HotelReservation
{
 public static void main(String[]args)
 {
 Scanner Sc=new Scanner(System.in);
 int standardRooms=5;
 int deluxeRooms=3;
 int suiteRooms=2;
 System.out.println("welcome to codealpha hotel reservation system");
 while(true)
 {
  System.out.println("\n 1. view available rooms & rates");
  System.out.println("2. book a room");
  System.out.println("3. exit system");
  System.out.print("choose an option");
   int choice=Sc.nextInt();
  if (choice == 3) {
                System.out.println("Thank you for using our system. Goodbye!");
                break;
            }
            
            if (choice == 1) {
                System.out.println("\n===== ROOM AVAILABILITY & RATES =====");
                System.out.println("1. Standard Room  | Price: $100/night | Available: " + standardRooms);
                System.out.println("2. Deluxe Room    | Price: $200/night | Available: " + deluxeRooms);
                System.out.println("3. Luxury Suite   | Price: $400/night | Available: " + suiteRooms);
                System.out.println("=====================================");
            } 
            else if (choice == 2) {
                System.out.println("\nWhich category would you like to book? (Enter 1, 2, or 3): ");
                int roomType = Sc.nextInt();
                
                System.out.print("Enter your name for the reservation: ");
                Sc.nextLine(); // Clear scanner buffer
                String guestName = Sc.nextLine();
                
                int price = 0;
                boolean bookingSuccess = false;
                
                if (roomType == 1 && standardRooms > 0) {
                    price = 100;
                    standardRooms--;
                    bookingSuccess = true;
                } else if (roomType == 2 && deluxeRooms > 0) {
                    price = 200;
                    deluxeRooms--;
                    bookingSuccess = true;
                } else if (roomType == 3 && suiteRooms > 0) {
                    price = 400;
                    suiteRooms--;
                    bookingSuccess = true;
                } else {
                    System.out.println("Sorry, that room category is fully booked or invalid!");
                }
                
                if (bookingSuccess) {
                    // Simulate payment
                    System.out.println("\n--- Processing Simulated Payment ---");
                    System.out.println("Total Amount Due: $" + price);
                    System.out.print("Enter payment amount to confirm: $");
                    int payment = Sc.nextInt();
                    
                    if (payment >= price) {
                        System.out.println("\n===== RESERVATION CONFIRMED =====");
                        System.out.println("Guest Name: " + guestName);
                        System.out.println("Room booked successfully!");
                        System.out.println("Payment Received: $" + payment);
                        if (payment > price) {
                            System.out.println("Change Returned: $" + (payment - price));
                        }
                        System.out.println("==================================");
                    } else {
                        System.out.println("Insufficient payment. Reservation cancelled.");
                        // Revert the room count if payment fails
                        if (roomType == 1) standardRooms++;
                        if (roomType == 2) deluxeRooms++;
                        if (roomType == 3) suiteRooms++;
                    }
                }
            } else {
                System.out.println("Invalid choice. Please select a valid option.");
            }
        }
        
        Sc.close();
    }
}