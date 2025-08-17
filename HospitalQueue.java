import java.util.*;
public class HospitalQueue {
    static class Patient {
        final String name;
        final int age;
        final String condition; 

        Patient(String name, int age, String condition) {
            this.name = name;
            this.age = age;
            this.condition = condition.toUpperCase();
        }

        @Override
        public String toString() {
            return name + " (Age: " + age + ", " + condition + ")";
        }
    }

    // Two FIFO queues to preserve arrival order within each condition
    private final Queue<Patient> criticalQ = new LinkedList<>();
    private final Queue<Patient> normalQ   = new LinkedList<>();
    public void addPatient(String name, int age, String condition) {
        Patient p = new Patient(name, age, condition);
        if ("CRITICAL".equals(p.condition)) criticalQ.add(p);
        else normalQ.add(p); // treat anything else as NORMAL
        System.out.println("Added: " + p);
    }
    public void nextPatient() {
        Patient p = !criticalQ.isEmpty() ? criticalQ.poll() : normalQ.poll();
        if (p == null) System.out.println("No patients are waiting.");
        else System.out.println("NEXT -> " + p);
    }

    // Show current waiting list in the order they'll be called
    public void showWaiting() {
        if (criticalQ.isEmpty() && normalQ.isEmpty()) {
            System.out.println("Waiting list is empty.");
            return;
        }
        System.out.println("Waiting Patients (call order):");
        int idx = 1;
        for (Patient p : criticalQ) System.out.println((idx++) + ". " + p);
        for (Patient p : normalQ)   System.out.println((idx++) + ". " + p);
    }

    // Simple menu loop
    public static void main(String[] args) {
        HospitalQueue h = new HospitalQueue();
        Scanner sc = new Scanner(System.in);

        System.out.println("Hospital Patient Queue System");
        System.out.println("Commands: ADD, NEXT, SHOW, EXIT");

        while (true) {
            System.out.print("> ");
            String cmd = sc.next().trim().toUpperCase();

            switch (cmd) {
                case "ADD": {
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    System.out.print("Condition (CRITICAL/NORMAL): ");
                    String cond = sc.next();
                    h.addPatient(name, age, cond);
                    break;
                }
                case "NEXT":
                    h.nextPatient();
                    break;
                case "SHOW":
                    h.showWaiting();
                    break;
                case "EXIT":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Unknown command. Use: ADD, NEXT, SHOW, EXIT");
            }
        }
    }
}