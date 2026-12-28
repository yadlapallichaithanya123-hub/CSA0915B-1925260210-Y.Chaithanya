import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Q4_ClassesObjectsConstructors {
    static class Patient {
        private String id, name;
        private int age;

        Patient(String id, String name) { this(id, name, 0); }
        Patient(String id, String name, int age) {
            if (id == null || id.isBlank() || age < 0)
                throw new IllegalArgumentException("Invalid patient details");
            this.id = id; this.name = name; this.age = age;
        }
        void display() { System.out.println(id + " " + name + " Age: " + age); }
    }
    static class Doctor {
        protected String id;
        protected BigDecimal fee;
        Doctor(String id, BigDecimal fee) { this.id = id; this.fee = fee; }
    }
    static class SpecialistDoctor extends Doctor {
        String speciality;
        SpecialistDoctor(String id, BigDecimal fee, String speciality) {
            super(id, fee);
            this.speciality = speciality;
        }
    }
    static class Appointment {
        Patient patient; SpecialistDoctor doctor; LocalDateTime time;
        Appointment(Patient p, SpecialistDoctor d, LocalDateTime t) {
            if (p == null || d == null || t == null) throw new IllegalArgumentException();
            patient = p; doctor = d; time = t;
        }
    }
    static class Bill {
        BigDecimal amount;
        Bill(BigDecimal amount) {
            if (amount.signum() < 0) throw new IllegalArgumentException("Negative bill");
            this.amount = amount;
        }
    }

    public static void main(String[] args) {
        Patient p = new Patient("P101", "Meena", 45);
        SpecialistDoctor d = new SpecialistDoctor("D01", new BigDecimal("400.00"), "Cardiology");
        Appointment a = new Appointment(p, d, LocalDateTime.now().plusDays(1));
        Bill b = new Bill(d.fee);
        p.display();
        System.out.println("Doctor: " + d.id + " " + d.speciality);
        System.out.println("Appointment: " + a.time);
        System.out.println("Bill: Rs. " + b.amount);
    }
}
