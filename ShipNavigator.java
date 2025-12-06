//Devin Dwight
import java.util.Scanner;
public class ShipNavigator {

	    public static void main(String[] args) {
	       
	    	Scanner input = new Scanner(System.in);

	        System.out.println("=== Ship Navigator ===");

	        // ===== First Cruise Ship =====
	        System.out.println("\nEnter details for Cruise Ship 1:");
	        System.out.print("Name: ");
	        String c1Name = input.nextLine();
	        System.out.print("Launch Date (mm/dd/yyyy): ");
	        String c1Date = input.nextLine();
	        System.out.print("Passenger Capacity: ");
	        int c1Passengers = input.nextInt();
	        System.out.print("Crew Members: ");
	        int c1Crew = input.nextInt();
	        input.nextLine(); // clear buffer

	        CruiseShip cruise1 = new CruiseShip(c1Name, c1Date, c1Passengers, c1Crew);

	        // ===== Second Cruise Ship =====
	        System.out.println("\nEnter details for Cruise Ship 2:");
	        System.out.print("Name: ");
	        String c2Name = input.nextLine();
	        System.out.print("Launch Date (mm/dd/yyyy): ");
	        String c2Date = input.nextLine();
	        System.out.print("Passenger Capacity: ");
	        int c2Passengers = input.nextInt();
	        System.out.print("Crew Members: ");
	        int c2Crew = input.nextInt();
	        input.nextLine();

	        CruiseShip cruise2 = new CruiseShip(c2Name, c2Date, c2Passengers, c2Crew);

	        // ===== Cargo Ship =====
	        System.out.println("\nEnter details for Cargo Ship:");
	        System.out.print("Name: ");
	        String cargoName = input.nextLine();
	        System.out.print("Launch Date (mm/dd/yyyy): ");
	        String cargoDate = input.nextLine();
	        System.out.print("Tonnage (DWT): ");
	        double tonnage = input.nextDouble();
	        System.out.print("Maximum Speed (knots): ");
	        double speed = input.nextDouble();

	        CargoShip cargo = new CargoShip(cargoName, cargoDate, tonnage, speed);

	        // ===== Display Output =====
	        System.out.println("\n=== Ship Information Summary ===");
	        System.out.println("\n" + cruise1);
	        System.out.println("\n" + cruise2);
	        System.out.println("\n" + cargo);

	    }
	}


