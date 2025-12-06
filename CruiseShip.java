//Devin Dwight
public class CruiseShip extends Ship {

	    // ===== Instance Variables =====
	    private int passengerCapacity;
	    private int crewCount;

	    // ===== Default Constructor =====
	    public CruiseShip() {
	        super();
	        this.passengerCapacity = 0;
	        this.crewCount = 0;
	    }

	    // ===== Parameterized Constructor =====
	    public CruiseShip(String name, String launchDate, int passengers, int crew) {
	        super(name, launchDate);
	        this.setPassengerCapacity(passengers);
	        this.setCrewCount(crew);
	    }

	    // ===== Accessors =====
	    public int getPassengerCapacity() {
	        return this.passengerCapacity;
	    }

	    public int getCrewCount() {
	        return this.crewCount;
	    }

	    // ===== Mutators =====
	    public void setPassengerCapacity(int passengers) {
	        if (passengers >= 0) {
	            this.passengerCapacity = passengers;
	        } else {
	            System.out.println("Invalid passenger capacity.");
	        }
	    }

	    public void setCrewCount(int crew) {
	        if (crew >= 0) {
	            this.crewCount = crew;
	        } else {
	            System.out.println("Invalid crew count.");
	        }
	    }

	    // ===== toString Method =====
	    //Override
	    public String toString() {
	        return "Cruise Ship Name: " + this.getName() +
	               "\nPassenger Capacity: " + this.passengerCapacity +
	               "\nCrew Members: " + this.crewCount;
	    }
	}



