import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

public class Q10_IntegratedHealthCentre {
    enum ConsultationMode { IN_PERSON, TELE }
    enum PaymentStatus { UNPAID, PAID }

    static class Patient {
        private final String id, name;
        private final int age;
        private final boolean emergency, senior;
        private final LocalDateTime registeredAt;

        Patient(String id, String name, int age, boolean emergency) {
            if (id == null || id.isBlank() || name == null || name.isBlank() || age < 0 || age > 120)
                throw new IllegalArgumentException("Invalid patient details");
            this.id = id; this.name = name; this.age = age;
            this.emergency = emergency; this.senior = age >= 60;
            this.registeredAt = LocalDateTime.now();
        }
        String getId() { return id; }
        String getName() { return name; }
        int priority() { return emergency ? 3 : senior ? 2 : 1; }
        LocalDateTime registeredAt() { return registeredAt; }
    }

    static class Doctor {
        String id, name, speciality;
        BigDecimal fee;
        Set<LocalDateTime> bookedSlots = new HashSet<>();
        Doctor(String id, String name, String speciality, BigDecimal fee) {
            if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Invalid fee");
            this.id = id; this.name = name; this.speciality = speciality; this.fee = fee;
        }
        boolean book(LocalDateTime time) { return bookedSlots.add(time); }
    }

    static class Appointment {
        Patient patient;
        Doctor doctor;
        LocalDateTime time;
        ConsultationMode mode;
        Appointment(Patient p, Doctor d, LocalDateTime t, ConsultationMode mode) {
            patient = p; doctor = d; time = t; this.mode = mode;
        }
    }

    interface FeePolicy { BigDecimal calculate(BigDecimal base, Patient patient); }
    static class StandardFeePolicy implements FeePolicy {
        public BigDecimal calculate(BigDecimal base, Patient patient) { return base; }
    }
    static class SubsidyFeePolicy implements FeePolicy {
        public BigDecimal calculate(BigDecimal base, Patient patient) {
            return patient.senior ? base.multiply(new BigDecimal("0.75")) : base;
        }
    }

    static class HealthCentre {
        Map<String, Patient> patients = new LinkedHashMap<>();
        List<Doctor> doctors = new ArrayList<>();
        List<Appointment> appointments = new ArrayList<>();
        PriorityQueue<Patient> waiting = new PriorityQueue<>(
            Comparator.comparingInt(Patient::priority).reversed()
                      .thenComparing(Patient::registeredAt)
        );

        void register(Patient p) {
            if (patients.putIfAbsent(p.getId(), p) != null)
                throw new IllegalArgumentException("Duplicate patient ID");
            System.out.println("Registered: " + p.getName());
        }
        void addDoctor(Doctor d) { doctors.add(d); }
        void addToQueue(Patient p) { waiting.add(p); }
        Patient nextPatient() { return waiting.poll(); }

        Appointment book(Patient p, Doctor d, LocalDateTime time, ConsultationMode mode) {
            if (!d.book(time)) throw new IllegalArgumentException("Doctor slot already booked");
            Appointment a = new Appointment(p, d, time, mode);
            appointments.add(a);
            return a;
        }
        BigDecimal generateBill(Appointment a, FeePolicy policy) {
            return policy.calculate(a.doctor.fee, a.patient).setScale(2, java.math.RoundingMode.HALF_UP);
        }
    }

    public static void main(String[] args) {
        HealthCentre centre = new HealthCentre();
        Doctor doctor = new Doctor("D01", "Dr. Kumar", "General Medicine", new BigDecimal("400.00"));
        centre.addDoctor(doctor);

        Patient regular = new Patient("P101", "Arun", 35, false);
        Patient senior = new Patient("P102", "Meena", 68, false);
        Patient emergency = new Patient("P103", "Ravi", 45, true);
        centre.register(regular);
        centre.register(senior);
        centre.register(emergency);

        centre.addToQueue(regular);
        centre.addToQueue(senior);
        centre.addToQueue(emergency);
        System.out.println("\\nQueue service order:");
        Patient next;
        while ((next = centre.nextPatient()) != null)
            System.out.println(next.getName() + " (priority " + next.priority() + ")");

        LocalDateTime slot = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0).withNano(0);
        Appointment appointment = centre.book(senior, doctor, slot, ConsultationMode.TELE);
        BigDecimal bill = centre.generateBill(appointment, new SubsidyFeePolicy());
        System.out.println("\\nAppointment mode: " + appointment.mode);
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Subsidised bill: Rs. " + bill);
        System.out.println("Total registered patients: " + centre.patients.size());
    }
}
