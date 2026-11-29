import java.util.Scanner;

class Hospital {
    static String hospital1 = "Apollo Hospitals Bangalore";
    static String hospital2 = "Apollo Hospitals Chennai";
    static String hospital3 = "AH Hyderabad";

    public static final int MAXIMUM_PATIENTS = 100;
}

class Patient {
    private int patientId;
    private String patientName;
    private int age;
    private String diagnosis;
    private String hospitalName;

    public Patient(int patientId, String patientName, int age, String diagnosis, String hospitalName) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.diagnosis = diagnosis;
        this.hospitalName = hospitalName;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public int getAge() {
        return age;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public void setAge(int age) {
        if (age >= 1 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid Age");
        }
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
        System.out.println("Patient Record Updated");
    }

    public void displayPatientDetails() {

        System.out.println("\n-----------------------------");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Diagnosis: " + diagnosis);
        System.out.println("Hospital Name: " + hospitalName);
    }
}


public class apollomodified {
   public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("AVAILABLE HOSPITALS");
        System.out.println("1. " + Hospital.hospital1);
        System.out.println("2. " + Hospital.hospital2);
        System.out.println("3. " + Hospital.hospital3);

        Patient[] patients = new Patient[5];

        System.out.println("\nENTER DETAILS OF 5 PATIENTS");
        for (int i = 0; i < 5; i++) {
            System.out.println("\nEnter details for Patient " + (i + 1));

            System.out.print("Enter Patient ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();
            while (age < 1 || age > 100) {

                System.out.println("Invalid Age");
                System.out.print("Enter Age again (1-100): ");
                age = sc.nextInt();
                sc.nextLine();
            }

            System.out.print("Enter Diagnosis: ");
            String diagnosis = sc.nextLine();
            
            System.out.println("\nSelect Hospital");
            System.out.println("1. " + Hospital.hospital1);
            System.out.println("2. " + Hospital.hospital2);
            System.out.println("3. " + Hospital.hospital3);

            System.out.print("Enter choice (1-3): ");
            int choice = sc.nextInt();
            sc.nextLine();

            String selectedHospital;

            if (choice == 1) {
                selectedHospital = Hospital.hospital1;
            } else if (choice == 2) {
                selectedHospital = Hospital.hospital2;
            } else {
                selectedHospital = Hospital.hospital3;
            }

            patients[i] = new Patient(id,name,age,diagnosis,selectedHospital);

            System.out.println("Patient Record Created");
        }

        System.out.println("\n\n===== ALL PATIENT RECORDS =====");

        for (int i = 0; i < 5; i++) {
            patients[i].displayPatientDetails();
        }

        System.out.println("\nMaximum Patients Allowed: " + Hospital.MAXIMUM_PATIENTS);

        sc.close();
    }
}