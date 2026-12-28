import java.util.*;

public class Q1_ProblemAnalysis {
    static class Patient {
        String id, name;
        int age;
        Patient(String id, String name, int age) {
            this.id = id; this.name = name; this.age = age;
        }
    }
    static class Doctor {
        String id, name, speciality;
        Doctor(String id, String name, String speciality) {
            this.id = id; this.name = name; this.speciality = speciality;
        }
    }
    static class Appointment {
        Patient patient; Doctor doctor; String dateTime;
        Appointment(Patient p, Doctor d, String dateTime) {
            patient = p; doctor = d; this.dateTime = dateTime;
        }
    }
    static class Bill {
        Patient patient; double amount;
        Bill(Patient p, double amount) { patient = p; this.amount = amount; }
    }

    public static void main(String[] args) {
        Patient p = new Patient("P101", "Arun", 65);
        Doctor d = new Doctor("D01", "Dr. Kumar", "General Medicine");
        Appointment a = new Appointment(p, d, "29-12-2026 09:30");
        Bill b = new Bill(p, 250.00);

        System.out.println("HEALTH CENTRE SYSTEM");
        System.out.println("Patient: " + a.patient.name + " (" + a.patient.id + ")");
        System.out.println("Doctor: " + a.doctor.name + " - " + a.doctor.speciality);
        System.out.println("Appointment: " + a.dateTime);
        System.out.printf("Bill: Rs. %.2f%n", b.amount);
        System.out.println("Rules: unique patient IDs, unique daily tokens, no doctor slot conflicts.");
    }
}
