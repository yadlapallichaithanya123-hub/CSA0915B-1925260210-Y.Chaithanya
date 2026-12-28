public class Q7_OverridingPolymorphism {
    static class Patient {
        int calculatePriority() { return 1; }
        double calculateFee(double fee) { return fee; }
        double calculateFee(double fee, double discount) { return fee - discount; }
    }
    static class SeniorPatient extends Patient {
        @Override int calculatePriority() { return 2; }
    }
    static class EmergencyPatient extends Patient {
        @Override int calculatePriority() { return 3; }
    }

    public static void main(String[] args) {
        Patient[] queue = {new Patient(), new SeniorPatient(), new EmergencyPatient()};
        for (Patient p : queue) {
            System.out.println("Priority: " + p.calculatePriority());
        }

        Patient p = new Patient();
        System.out.println("Normal fee: " + p.calculateFee(300));
        System.out.println("Fee after discount: " + p.calculateFee(300, 50));
        System.out.println("Runtime polymorphism calls the method of the actual object.");
    }
}
