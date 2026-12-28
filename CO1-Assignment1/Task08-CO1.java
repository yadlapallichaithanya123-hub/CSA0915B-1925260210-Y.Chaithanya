public class Q8_AbstractClassInterfaces {
    abstract static class Patient {
        String id, name;
        Patient(String id, String name) { this.id = id; this.name = name; }
        abstract int calculatePriority();
        void display() { System.out.println(name + " priority: " + calculatePriority()); }
    }
    interface Notifiable {
        void sendNotification(String message);
        default void sendReminder() { sendNotification("Appointment reminder"); }
        static boolean isValidMessage(String message) {
            return message != null && !message.isBlank();
        }
    }
    interface QueueEligible {
        boolean canJoinQueue();
    }
    static class EmergencyPatient extends Patient implements Notifiable, QueueEligible {
        EmergencyPatient(String id, String name) { super(id, name); }
        @Override int calculatePriority() { return 3; }
        @Override public void sendNotification(String message) {
            if (Notifiable.isValidMessage(message)) System.out.println("Notification: " + message);
        }
        @Override public boolean canJoinQueue() { return true; }
    }

    public static void main(String[] args) {
        EmergencyPatient p = new EmergencyPatient("P101", "Asha");
        p.display();
        p.sendReminder();
        System.out.println("Can join queue: " + p.canJoinQueue());
    }
}
