
public class GeneralPractitioner extends HealthProfessional {
    // Unique instance variable: Number of years of general practice experience
    private int yearsOfExperience;

    /**
     * Default constructor (no-arg constructor)
     * Calls parent class default constructor and initializes unique variable
     */
    public GeneralPractitioner() {
        super(); // Call parent class default constructor
        this.yearsOfExperience = 0;
    }

    /**
     * Parameterized constructor
     * Initializes all parent class attributes and child class unique attribute
     * @param id Numeric ID (inherited from HealthProfessional)
     * @param name Full name (inherited from HealthProfessional)
     * @param qualification Professional qualification (inherited from HealthProfessional)
     * @param yearsOfExperience Years of general practice experience (unique to GP)
     */
    public GeneralPractitioner(int id, String name, String qualification, int yearsOfExperience) {
        super(id, name, qualification); // Call parent class parameterized constructor
        this.yearsOfExperience = yearsOfExperience;
    }

    // Getter and Setter for unique variable
    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    /**
     * Overrides parent class method to print complete GP details
     * Includes health professional type and all inherited + unique attributes
     */
    @Override
    public void printDetails() {
        System.out.println("\n=== Health Professional Type: General Practitioner ===");
        super.printDetails(); // Call parent class method to print inherited attributes
        System.out.println("Years of General Practice Experience: " + yearsOfExperience);
    }
}
