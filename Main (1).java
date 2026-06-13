import java.util.Scanner;

class Patient {
    private String name;

    public Patient(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Doctor {
    private String name;
    private String status;

    public Doctor(String name, String status) {
        this.name = name;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }
}

class Appointment {
    Patient patient;
    Doctor doctor;

    public Appointment(Patient p, Doctor d) {
        patient = p;
        doctor = d;
    }

    public void show() {
        System.out.println("Appointment Booked Successfully!");
        System.out.println(patient.getName() +
                " is consulting Dr. " + doctor.getName());
    }
}

class EmergencyAppointment extends Appointment {

    public EmergencyAppointment(Patient p, Doctor d) {
        super(p, d);
    }

    @Override
    public void show() {
        System.out.println("Emergency Appointment Booked Successfully!");
        System.out.println(patient.getName() +
                " is immediately consulting Dr. " + doctor.getName());
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Doctor[] doctors = {
            new Doctor("Ravi", "Busy"),
            new Doctor("Priya", "Busy"),
            new Doctor("Arun", "Available"),
            new Doctor("Kumar", "Available"),
            new Doctor("Meena", "Available")
        };

        System.out.print("Enter Patient Name: ");
        String patientName = sc.nextLine();
        Patient patient = new Patient(patientName);

        System.out.print("Choose Doctor: ");
        String chosenDoctor = sc.nextLine();

        System.out.print("Is this an emergency appointment? (yes/no): ");
        String emergency = sc.nextLine();

        Doctor assignedDoctor = null;

        for (int i = 0; i < doctors.length; i++) {

            if (doctors[i].getName().equalsIgnoreCase(chosenDoctor)) {

                if (doctors[i].getStatus().equalsIgnoreCase("Available")) {

                    System.out.println("Doctor " +
                            doctors[i].getName() +
                            " is Available.");

                    assignedDoctor = doctors[i];

                } else {

                    System.out.println("Doctor " +
                            doctors[i].getName() +
                            " is Busy.");

                    System.out.println("Assigning Next Available Doctor...");

                    for (int j = i + 1; j < doctors.length; j++) {

                        if (doctors[j].getStatus().equalsIgnoreCase("Available")) {

                            assignedDoctor = doctors[j];

                            System.out.println("Doctor " +
                                    doctors[j].getName() +
                                    " is Available.");

                            break;
                        }
                    }
                }
                break;
            }
        }

        if (assignedDoctor == null) {

            System.out.println("No Doctor Available.");

        } else {

            Appointment appointment;

            if (emergency.equalsIgnoreCase("yes")) {

                appointment = new EmergencyAppointment(
                        patient, assignedDoctor);

            } else {

                appointment = new Appointment(
                        patient, assignedDoctor);
            }

            System.out.println("\nHospital Appointment Details:");
            appointment.show();
        }

        sc.close();
    }
}
