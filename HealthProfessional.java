
public class HealthProfessional {
    // Required instance variables: ID (numbers only) and name
    private int id; // ID restricted to numeric values
    private String name;
    // Additional instance variable: Professional qualification (relevant to all health workers)
    private String qualification;

    /**
     * Default constructor (no-arg constructor)
     * Initializes instance variables to default values
     */
    public HealthProfessional() {
        this.id = 0;
        this.name = "Unknown";
        this.qualification = "Unspecified";
    }

    /**
     * Parameterized constructor
     * Initializes all instance variables with provided values
     * @param id Numeric ID of the health professional
     * @param name Full name of the health professional
     * @param qualification Professional qualification (e.g., "MBBS", "RN")
     */
    public HealthProfessional(int id, String name, String qualification) {
        this.id = id;
        this.name = name;
        this.qualification = qualification;
    }

    // Getters (for accessing private variables in child classes and Appointment class)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getQualification() {
        return qualification;
    }

    // Setters (for potential updates to attributes)
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    /**
     * Prints all instance variables of the HealthProfessional
     * Follows readable formatting for clarity
     */
    public void printDetails() {
        System.out.println("Health Professional ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Qualification: " + qualification);
    }
}
