public class Q5_StaticMembersLifecycle {
    static class Centre {
        private static long nextToken = 1;
        private static int registeredPatients = 0;

        static synchronized long generateToken() { return nextToken++; }
        static void registerPatient() { registeredPatients++; }
        static int getRegisteredPatients() { return registeredPatients; }
    }
    static class Patient {
        String name;
        Patient(String name) { this.name = name; Centre.registerPatient(); }
    }

    public static void main(String[] args) {
        Patient p1 = new Patient("Ravi");
        Patient p2 = new Patient("Sita");
        System.out.println("Token for " + p1.name + ": " + Centre.generateToken());
        System.out.println("Token for " + p2.name + ": " + Centre.generateToken());
        System.out.println("Registered patients: " + Centre.getRegisteredPatients());

        p1 = null; // The object may become eligible for garbage collection if no other reference exists.
        System.out.println("A dereferenced object may be garbage-collected by the JVM.");
    }
}
