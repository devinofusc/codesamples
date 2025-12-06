//Devin Dwight
public class Ship {
	
	// ===== Instance Variables =====
	    private String name;
	    private String launchDate; // format: mm/dd/yyyy

	    // ===== Default Constructor =====
	    public Ship() {
	        this.name = "Unknown Ship";
	        this.launchDate = "01/01/2000";
	    }

	    // ===== Parameterized Constructor =====
	    public Ship(String name, String launchDate) {
	        this.setName(name);
	        this.setLaunchDate(launchDate);
	    }

	    // ===== Accessors =====
	    public String getName() {
	        return this.name;
	    }

	    public String getLaunchDate() {
	        return this.launchDate;
	    }

	    // ===== Mutators =====
	    public void setName(String name) {
	        if (name != null && !name.trim().isEmpty()) {
	            this.name = name;
	        }
	    }

	    // Only allow launch years between 1990 and 2019
	    public void setLaunchDate(String launchDate) {
	        if (launchDate != null && launchDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
	            int year = Integer.parseInt(launchDate.substring(6));
	            if (year >= 1990 && year <= 2019) {
	                this.launchDate = launchDate;
	            } else {
	                System.out.println("Invalid year. Launch year must be between 1990 and 2019.");
	                this.launchDate = "01/01/2000";
	            }
	        } else {
	            System.out.println("Invalid date format. Use mm/dd/yyyy.");
	            this.launchDate = "01/01/2000";
	        }
	    }

	    // ===== toString Method =====
	    //Override Method
	    public String toString() {
	        return "Ship Name: " + this.name +
	               "\nLaunch Date: " + this.launchDate;
	    }
	}


