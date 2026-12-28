public class Q6_InheritanceHierarchy {
    static class Patient {
        protected String id, name;
        protected int age;
        Patient(String id, String name, int age) {
            this.id = id; this.name = name; this.age = age;
        }
        int calculatePriority() { return 1; }
        void display() { System.out.println(name + " priority: " + calculatePriority()); }
    }
    static class WalkInPatient extends Patient {
        WalkInPatient(String id, String name, int age) { super(id, name, age); }
    }
    static class AppointmentPatient extends Patient {
        AppointmentPatient(String id, String name, int age) { super(id, name, age); }
        @Override int calculatePriority() { return 2; }
    }
    static class EmergencyPatient extends Patient {
        EmergencyPatient(String id, String name, int age) { super(id, name, age); }
        @Override int calculatePriority() { return 3; }
    }

    public static void main(String[] args) {
        Patient[] patients = {
            new WalkInPatient("P1", "Kiran", 30),
            new AppointmentPatient("P2", "Lakshmi", 60),
            new EmergencyPatient("P3", "Rahul", 40)
        };
        for (Patient p : patients) p.display();
    }
}
