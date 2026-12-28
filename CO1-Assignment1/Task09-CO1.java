import java.math.BigDecimal;

public class Q9_EncapsulationPackagesValidation {
    static class Patient {
        private final String patientId;
        private String name;
        private int age;

        Patient(String patientId, String name, int age) {
            if (patientId == null || patientId.isBlank())
                throw new IllegalArgumentException("Patient ID cannot be blank");
            if (name == null || name.isBlank())
                throw new IllegalArgumentException("Name cannot be blank");
            if (age < 0 || age > 120)
                throw new IllegalArgumentException("Age must be between 0 and 120");
            this.patientId = patientId.trim();
            this.name = name.trim();
            this.age = age;
        }
        public String getPatientId() { return patientId; }
        public String getName() { return name; }
        public int getAge() { return age; }
        public void setAge(int age) {
            if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age");
            this.age = age;
        }
    }
    static class Bill {
        private BigDecimal fee;
        Bill(BigDecimal fee) { setFee(fee); }
        public void setFee(BigDecimal fee) {
            if (fee == null || fee.signum() < 0)
                throw new IllegalArgumentException("Fee cannot be negative or null");
            this.fee = fee;
        }
        public BigDecimal getFee() { return fee; }
    }

    public static void main(String[] args) {
        try {
            Patient p = new Patient("P101", "Divya", 20);
            Bill b = new Bill(new BigDecimal("250.00"));
            p.setAge(21);
            System.out.println("Patient: " + p.getPatientId() + ", " + p.getName());
            System.out.println("Updated age: " + p.getAge());
            System.out.println("Bill: Rs. " + b.getFee());
            // Uncomment to test validation: p.setAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }
    }
}
