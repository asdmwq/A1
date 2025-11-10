
public class Appointment {
    // Instance variables for patient details
    private String patientName;
    private String patientMobile;
    // Instance variable for appointment time slot (e.g., "08:00", "14:30")
    private String timeSlot;
    // Instance variable for selected health professional (polymorphic: accepts any child class of HealthProfessional)
    private HealthProfessional selectedProfessional;

    /**
     * Default constructor (no-arg constructor)
     * Initializes instance variables to default values
     */
    public Appointment() {
        this.patientName = "Unknown";
        this.patientMobile = "Unspecified";
        this.timeSlot = "Unspecified";
        this.selectedProfessional = new HealthProfessional();
    }

    /**
     * Parameterized constructor
     * Initializes all instance variables with provided values
     * @param patientName Name of the patient
     * @param patientMobile Mobile phone number of the patient
     * @param timeSlot Preferred appointment time slot
     * @param selectedProfessional Selected health professional (GP/Pediatrician)
     */
    public Appointment(String patientName, String patientMobile, String timeSlot, HealthProfessional selectedProfessional) {
        this.patientName = patientName;
        this.patientMobile = patientMobile;
        this.timeSlot = timeSlot;
        this.selectedProfessional = selectedProfessional;
    }

    // Getters (for accessing variables in appointment management methods)
    public String getPatientMobile() {
        return patientMobile;
    }

    public HealthProfessional getSelectedProfessional() {
        return selectedProfessional;
    }

    // Setters (for potential appointment updates)
    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setPatientMobile(String patientMobile) {
        this.patientMobile = patientMobile;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public void setSelectedProfessional(HealthProfessional selectedProfessional) {
        this.selectedProfessional = selectedProfessional;
    }

    /**
     * Prints all appointment details in a readable format
     * Includes patient info, time slot, and selected health professional details
     */
    public void printAppointmentDetails() {
        System.out.println("\n--- Appointment Details ---");
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Mobile: " + patientMobile);
        System.out.println("Appointment Time Slot: " + timeSlot);
        System.out.println("Selected Health Professional Details:");
        selectedProfessional.printDetails(); // Polymorphic call: prints GP/Pediatrician specific details
        System.out.println("---------------------------");
    }
}
