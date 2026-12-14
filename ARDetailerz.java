import java.util.Scanner;

    public class ARDetailerz {
        
    



    public static void main(String[] args) {


        System.out.println("----------------------");
        System.out.println("AR DETAILERZ"); 
        System.out.println("BUSINESS MANAGEMENT SYSTEM");
        System.out.println("------------------------");

        int choice = 0;

        Scanner scanner = new Scanner(System.in);
        String[] customerNames = new String[10];
        String[] bookedServices = new String[10];
        int[] bookingPrices = new int[10];
        Booking[] bookings = new Booking[10];

        int bookingCount = 0;
        
        while  (choice  != 8)  {

        displayMenu();
        System.out.println("1. Exterior Wash");
        System.out.println("2. Interior Wash");
        System.out.println("3. Machine Polishing");
        System.out.println("4. Ceramic Coating");
        System.out.println("5. A full service");
        System.out.println("6. View all bookings");
        System.out.println("7. Business Report");
        System.out.println("8. Exit");
        System.out.println("Please make your selection");


        choice = scanner.nextInt();

       
        if (choice == 8)  {
            System.out.println("Thanks for using AR Detailerz!");
        } else if (choice == 6) {
            System.out.println ("BOOKING RECORDS");

            if (bookingCount == 0) {
                System.out.println("No bookings have been made yet");

            }else {
                for (int i = 0; i < bookingCount; i++) {
                    System.out.println("Customer:" + bookings [i].getCustomerName());
                    System.out.println("Service:" + bookings [i].getServiceName());
                    System.out.println("Price: £" + bookings [i].getServicePrice());

                }
            }
            } else if (choice == 7) {
            System.out.println("BUSINESS REPORT");
            System.out.println("Total bookings" + bookingCount);
            int totalRevenue = 0; 

            for (int i = 0; i < bookingCount; i++) {
                totalRevenue = totalRevenue + bookingPrices[i];
            }

            System.out.println("Total revenue: £" + totalRevenue);
        }

        else {

         // Existing service selection and booking number goes here
        String serviceName= "";
        int servicePrice = 0;
        System.out.println("Your selected option" + choice);

         if (choice >=1 && choice <=5) {

        if (choice == 1 ) {
            serviceName = "Exterior Wash";
            servicePrice = 20;
        }
        else if (choice == 2) {
            serviceName = "Interior Wash";
            servicePrice = 20;
        }
        else if (choice == 3 ) {
            serviceName = "Machine Polishing";
            servicePrice = 100;
        
        }
        else if (choice == 4) {
            serviceName = "Ceramic Coating";
            servicePrice = 150;
        }

        
        else if (choice == 5) {
            System.out.println("A full service ");
            serviceName = "Full Service";
            servicePrice = 200;


        }

         bookedServices[bookingCount] = serviceName;
         bookingPrices[bookingCount] = servicePrice;


           
        } else {

    
            System.out.println(" Invalid choice. Please select 1-8");
        }

            bookings[bookingCount] = new Booking ();

            System.out.println("Enter customer name");


            customerNames[bookingCount] = scanner.next();

            bookings[bookingCount] = new Booking();
            bookings[bookingCount].setCustomerName(customerNames[bookingCount]);
            bookings[bookingCount].setServiceName(serviceName);
            bookings[bookingCount].setServicePrice(servicePrice);
            bookingCount++;


            System.out.println("-------------------------");
            System.out.println("BOOKING CONFIRMATION");
            System.out.println("--------------------------");

            System.out.println ("Customer name " + customerNames [bookingCount-1]);
            System.out.println("Service selected " + choice);
            System.out.println("Thank you for choosing AR Detailerz!");

            System.out.println("Thank you Customer");
     }//closes else



     }//closes while

       } //closes main  

       public static void displayMenu() {
        //menu instruction
       }
    
    }//closes class
    





    
