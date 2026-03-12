import java.util.*;

/*
Healthcare Booking Scheduling System
DSA Mini Project
*/

class Patient {
    int id;
    String name;
    int age;

    Patient(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
}

class Appointment {
    int patientId;
    String doctor;
    String date;
    String time;
    int priority;

    Appointment(int patientId, String doctor, String date, String time, int priority) {
        this.patientId = patientId;
        this.doctor = doctor;
        this.date = date;
        this.time = time;
        this.priority = priority;
    }
}

public class HealthcareSystem {

    // CO4: HashMap used for storing patient records and fast searching
    static HashMap<Integer, Patient> patients = new HashMap<>();

    // CO3: Queue used for normal appointment scheduling
    static Queue<Appointment> normalQueue = new LinkedList<>();

    // CO3: PriorityQueue used to prioritize emergency patients
    static PriorityQueue<Appointment> emergencyQueue =
            new PriorityQueue<>((a, b) -> b.priority - a.priority);

    static Scanner sc = new Scanner(System.in);
    static int patientCounter = 100;

    // Register Patient
    static void registerPatient() {

        System.out.print("\nEnter Name: ");
        String name = sc.next();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        int id = patientCounter++;
        patients.put(id, new Patient(id, name, age));

        System.out.println("Patient Registered. ID: " + id);
    }

    // Book Appointment
    static void bookAppointment() {

        System.out.print("\nEnter Patient ID: ");
        int id = sc.nextInt();

        if (!patients.containsKey(id)) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.println("Select Doctor");
        System.out.println("1 Cardiology");
        System.out.println("2 Neurology");
        System.out.println("3 Orthopedic");
        System.out.println("4 General");

        int c = sc.nextInt();

        String doctor = "";
        if (c == 1) doctor = "Cardiologist";
        else if (c == 2) doctor = "Neurologist";
        else if (c == 3) doctor = "Orthopedic";
        else doctor = "General Physician";

        System.out.print("Enter Date: ");
        String date = sc.next();

        System.out.print("Enter Time: ");
        String time = sc.next();

        System.out.print("Emergency? (1 Yes / 0 No): ");
        int e = sc.nextInt();

        Appointment ap = new Appointment(id, doctor, date, time, e);

        if (e == 1)
            emergencyQueue.add(ap);
        else
            normalQueue.add(ap);

        System.out.println("Appointment Booked.");
    }

    // CO2: Traversing HashMap to display patient records
    static void displayPatients() {

        System.out.println("\nPatient List");

        for (Patient p : patients.values())
            System.out.println("ID:" + p.id + " Name:" + p.name + " Age:" + p.age);
    }

    // Search Patient
    static void searchPatient() {

        System.out.print("\nEnter Patient ID: ");
        int id = sc.nextInt();

        Patient p = patients.get(id);

        if (p != null)
            System.out.println("Name: " + p.name + " Age: " + p.age);
        else
            System.out.println("Patient not found");
    }

    // Cancel Appointment
    static void cancelAppointment() {

        System.out.print("\nEnter Patient ID: ");
        int id = sc.nextInt();

        normalQueue.removeIf(a -> a.patientId == id);
        emergencyQueue.removeIf(a -> a.patientId == id);

        System.out.println("Appointment cancelled if existed.");
    }

    // CO3: Processing appointments using Queue and PriorityQueue
    static void processAppointments() {

        System.out.println("\nProcessing Emergency Patients");

        while (!emergencyQueue.isEmpty()) {
            Appointment a = emergencyQueue.poll();
            System.out.println("Patient ID: " + a.patientId + " Doctor: " + a.doctor);
        }

        System.out.println("\nProcessing Normal Patients");

        while (!normalQueue.isEmpty()) {
            Appointment a = normalQueue.poll();
            System.out.println("Patient ID: " + a.patientId + " Doctor: " + a.doctor);
        }
    }

    // CO1: Bubble Sort used to organize patient records
    static void sortPatients() {

        List<Patient> list = new ArrayList<>(patients.values());

        for (int i = 0; i < list.size() - 1; i++)
            for (int j = 0; j < list.size() - i - 1; j++)
                if (list.get(j).id > list.get(j + 1).id) {
                    Patient t = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, t);
                }

        System.out.println("\nSorted Patients");

        for (Patient p : list)
            System.out.println(p.id + " " + p.name);
    }

    // Main Menu
    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n---- Healthcare Booking System ----");
            System.out.println("1 Register Patient");
            System.out.println("2 Book Appointment");
            System.out.println("3 Display Patients");
            System.out.println("4 Search Patient");
            System.out.println("5 Cancel Appointment");
            System.out.println("6 Process Appointments");
            System.out.println("7 Sort Patients");
            System.out.println("0 Exit");

            System.out.print("\nEnter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: registerPatient(); break;
                case 2: bookAppointment(); break;
                case 3: displayPatients(); break;
                case 4: searchPatient(); break;
                case 5: cancelAppointment(); break;
                case 6: processAppointments(); break;
                case 7: sortPatients(); break;
            }

        } while (choice != 0);
    }
}