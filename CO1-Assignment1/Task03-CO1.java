import java.util.*;

public class Q3_DecisionAndIteration {
    static class Patient {
        String name;
        int priority;
        Patient(String name, int priority) { this.name = name; this.priority = priority; }
    }

    public static void main(String[] args) {
        String[] slots = {"09:00", "09:30", "10:00"};
        boolean[] booked = {true, false, false};
        boolean found = false;

        System.out.println("Searching for next available appointment:");
        for (int i = 0; i < slots.length; i++) {
            if (booked[i]) continue;
            System.out.println("Available slot: " + slots[i]);
            booked[i] = true;
            found = true;
            break;
        }
        if (!found) System.out.println("No slot available");

        PriorityQueue<Patient> queue = new PriorityQueue<>(
            (a, b) -> Integer.compare(b.priority, a.priority)
        );
        queue.add(new Patient("Regular Patient", 1));
        queue.add(new Patient("Senior Citizen", 2));
        queue.add(new Patient("Emergency Patient", 3));

        System.out.println("\\nNext patients in queue:");
        while (!queue.isEmpty()) {
            Patient p = queue.poll();
            System.out.println(p.name + " - priority " + p.priority);
        }
        if (queue.isEmpty()) System.out.println("Queue is now empty");
    }
}
