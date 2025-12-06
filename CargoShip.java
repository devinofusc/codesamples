//Devin Dwight
public class CargoShip extends Ship {

	    // ===== Instance Variables =====
	    private double tonnage; // DWT (Dead Weight Tonnage)
	    private double maxSpeed; // in knots

	    // ===== Default Constructor =====
	    public CargoShip() {
	        super();
	        this.tonnage = 0.0;
	        this.maxSpeed = 0.0;
	    }

	    // ===== Parameterized Constructor =====
	    public CargoShip(String name, String launchDate, double tonnage, double maxSpeed) {
	        super(name, launchDate);
	        this.setTonnage(tonnage);
	        this.setMaxSpeed(maxSpeed);
	    }

	    // ===== Accessors =====
	    public double getTonnage() {
	        return this.tonnage;
	    }

	    public double getMaxSpeed() {
	        return this.maxSpeed;
	    }

	    // ===== Mutators =====
	    public void setTonnage(double tonnage) {
	        if (tonnage >= 0) {
	            this.tonnage = tonnage;
	        } else {
	            System.out.println("Invalid tonnage.");
	        }
	    }

	    public void setMaxSpeed(double maxSpeed) {
	        if (maxSpeed >= 0) {
	            this.maxSpeed = maxSpeed;
	        } else {
	            System.out.println("Invalid maximum speed.");
	        }
	    }

	    // ===== toString Method =====
	    //Override
	    public String toString() {
	        return "Cargo Ship Name: " + this.getName() +
	               "\nTonnage (DWT): " + this.tonnage +
	               "\nMaximum Speed: " + this.maxSpeed + " knots";
	    }
	}



