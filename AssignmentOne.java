import java.util.ArrayList;
import java.util.List;


public class AssignmentOne {
    // Static ArrayList to store Appointment objects (reusable across methods)
    private static List<Appointment> appointmentList = new ArrayList<>();

    public static void main(String[] args) {
        // ==============================================
        // Part 3 – Using classes and objects
        // ==============================================
        System.out.println("===== Part 3: Health Professional Objects =====");
        // Create 3 General Practitioner objects
        GeneralPractitioner gp1 = new GeneralPractitioner(101, "Dr. Sarah Miller", "MBBS, FRACGP", 8);
        GeneralPractitioner gp2 = new GeneralPractitioner(102, "Dr. John Lee", "MBBS, FRACGP", 12);
        GeneralPractitioner gp3 = new GeneralPractitioner(103, "Dr. Emily Chen", "MBBS, FRACGP", 5);

        // Create 2 Pediatrician objects
        Pediatrician pedia1 = new Pediatrician(201, "Dr. Lisa Wong", "MBBS, FRACP (Paeds)", "0-6 years");
        Pediatrician pedia2 = new Pediatrician(202, "Dr. Mark Taylor", "MBBS, FRACP (Paeds)", "7-18 years");

        // Print details of all health professionals
        gp1.printDetails();
        gp2.printDetails();
        gp3.printDetails();
        pedia1.printDetails();
        pedia2.printDetails();

        // Required separator line
        System.out.println("\n" + "------------------------------");

        // ==============================================
        // Part 5 – Collection of appointments
        // ==============================================
        System.out.println("\n===== Part 5: Appointment Management System =====");
        // 1. Create 2 appointments with General Practitioners
        createAppointment("Alice Smith", "0412345678", "09:00", gp1);
        createAppointment("Bob Johnson", "0487654321", "11:30", gp2);

        // 2. Create 2 appointments with Pediatricians
        createAppointment("Charlie Brown", "0423456789", "14:00", pedia1);
        createAppointment("Diana Prince", "0498765432", "16:00", pedia2);

        // 3. Print all existing appointments
        System.out.println("\n>>> Step 1: All Existing Appointments <<<");
        printExistingAppointments();

        // 4. Cancel an appointment (using patient mobile: 0487654321)
        System.out.println("\n>>> Step 2: Cancel Appointment (Mobile: 0487654321) <<<");
        cancelBooking("0487654321");

        // 5. Print updated appointments after cancellation
        System.out.println("\n>>> Step 3: Updated Appointments After Cancellation <<<");
        printExistingAppointments();

        // Required separator line
        System.out.println("\n" + "------------------------------");

        // GenAI Use Declaration
        System.out.println("\n=== GenAI Use Declaration ===");
        System.out.println("No generative AI was used in the homework.");
    }

    /**
     * Creates a new appointment and adds it to the ArrayList.
     * Validates that all required information is provided (no null/empty values).
     * @param patientName Name of the patient (cannot be null/empty)
     * @param patientMobile Mobile number of the patient (cannot be null/empty)
     * @param timeSlot Appointment time slot (cannot be null/empty)
     * @param professional Selected health professional (cannot be null)
     */
    private static void createAppointment(String patientName, String patientMobile, String timeSlot, HealthProfessional professional) {
        // Validation: Check for null or empty required fields
        if (patientName == null || patientName.trim().isEmpty() ||
            patientMobile == null || patientMobile.trim().isEmpty() ||
            timeSlot == null || timeSlot.trim().isEmpty() ||
            professional == null) {
            
            System.out.println("\nError: Failed to create appointment. All fields (name, mobile, time slot, professional) are required.");
            return;
        }

        // Create new Appointment object and add to the list
        Appointment newAppointment = new Appointment(patientName, patientMobile, timeSlot, professional);
        appointmentList.add(newAppointment);
        System.out.println("\nSuccess: Appointment created for patient '" + patientName + "'.");
    }

    /**
     * Prints all existing appointments in the ArrayList.
     * If no appointments exist, prints a notification message.
     */
    private static void printExistingAppointments() {
        if (appointmentList.isEmpty()) {
            System.out.println("No existing appointments in the system.");
            return;
        }

        System.out.println("Total Appointments: " + appointmentList.size());
        for (Appointment appt : appointmentList) {
            appt.printAppointmentDetails(); // Calls polymorphic print method
        }
    }

    /**
     * Cancels an appointment by searching for the patient's mobile number.
     * Removes the first matching appointment from the ArrayList.
     * @param patientMobile Mobile number of the patient to cancel the appointment for
     */
    private static void cancelBooking(String patientMobile) {
        // Iterate through the list to find matching mobile number
        for (int i = 0; i < appointmentList.size(); i++) {
            Appointment appt = appointmentList.get(i);
            if (appt.getPatientMobile().equals(patientMobile)) {
                // Remove the matching appointment
                appointmentList.remove(i);
                System.out.println("Success: Appointment for patient with mobile '" + patientMobile + "' has been cancelled.");
                return;
            }
        }

        // If no matching mobile number found
        System.out.println("Error: No appointment found for patient with mobile '" + patientMobile + "'.");
    }
}
