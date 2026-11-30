import java.util.Scanner;

    public class ARDetailerz {



    public static void main(String[] args) {


        System.out.println("----------------------");
        System.out.println("AR DETAILERZ"); 
        System.out.println("BUSINESS MANAGEMENT SYSTEM");
        System.out.println("------------------------");

        System.out.println("1. Interior Wash");
        System.out.println("2. Exterior Wash");
        System.out.println("3. Machine Polishing");
        System.out.println("4. Ceramic Coating");
        System.out.println("5. A full service");


        System.out.println("Please choose a service (1-5):");
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        String serviceName= "";
        int servicePrice = 0;
        System.out.println("Your selected option" + choice);

        Scanner Scanner = new Scanner(System.in);
        

        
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
            servicePrice= 150;
        }

        
        else if (choice == 4) {
            System.out.println("A full service ");

        
        }
        else {
            System.out.println(" Invalid choice. Please select 1-4");



        }



            System.out.println("Enter customer name");
            String customerName1= scanner.next();

            System.out.println("-------------------------");
            System.out.println("BOOKING CONFIRMATION");
            System.out.println("--------------------------");

            System.out.println ("Customer name " + customerName1);
            System.out.println("Service selected " + choice);
            System.out.println("Thank you for choosing AR Detailerz!");

            System.out.println("Thank you Customer");





        }

        }




    
