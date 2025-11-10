
public class Pediatrician extends HealthProfessional {
    // Unique instance variable: Age range of patients the pediatrician specializes in (e.g., "0-12 years")
    private String patientAgeRange;

    /**
     * Default constructor (no-arg constructor)
     * Calls parent class default constructor and initializes unique variable
     */
    public Pediatrician() {
        super(); // Call parent class default constructor
        this.patientAgeRange = "Unspecified";
    }

    /**
     * Parameterized constructor
     * Initializes all parent class attributes and child class unique attribute
     * @param id Numeric ID (inherited from HealthProfessional)
     * @param name Full name (inherited from HealthProfessional)
     * @param qualification Professional qualification (inherited from HealthProfessional)
     * @param patientAgeRange Specialized patient age range (unique to Pediatrician)
     */
    public Pediatrician(int id, String name, String qualification, String patientAgeRange) {
        super(id, name, qualification); // Call parent class parameterized constructor
        this.patientAgeRange = patientAgeRange;
    }

    // Getter and Setter for unique variable
    public String getPatientAgeRange() {
        return patientAgeRange;
    }

    public void setPatientAgeRange(String patientAgeRange) {
        this.patientAgeRange = patientAgeRange;
    }

    /**
     * Overrides parent class method to print complete Pediatrician details
     * Includes health professional type and all inherited + unique attributes
     */
    @Override
    public void printDetails() {
        System.out.println("\n=== Health Professional Type: Pediatrician ===");
        super.printDetails(); // Call parent class method to print inherited attributes
        System.out.println("Specialized Patient Age Range: " + patientAgeRange);
    }
}
