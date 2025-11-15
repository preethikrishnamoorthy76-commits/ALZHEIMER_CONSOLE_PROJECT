package reminder;
import java.util.PriorityQueue;
import java.util.Scanner;



public class ReminderManager {
    private PriorityQueue<Reminder> reminderQueue = new PriorityQueue<>();
    private Scanner sc = new Scanner(System.in);

    public ReminderManager(Scanner scanner) {
        this.sc = scanner;
    }
    

    public void startReminderMenu() {
        int choice;
        do {
            System.out.println("\n==============================");
            System.out.println("         REMINDER MENU");
            System.out.println("==============================");
            System.out.println("1. Add Reminder");
            System.out.println("2. View All Reminders");
            System.out.println("3. Get Next Reminder");
            System.out.println("4. Remove Next Reminder");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addReminder();
                    break;
                case 2:
                    viewReminders();
                    break;
                case 3:
                    getNextReminder();
                    break;
                case 4:
                    removeNextReminder();
                    break;
                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }

    private void addReminder() {
        System.out.print("Enter Reminder Title: ");
        String title = sc.nextLine();
        System.out.print("Enter Time (e.g., 08:00 AM): ");
        String time = sc.nextLine();
        System.out.print("Enter Priority (1 = High, 2 = Medium, 3 = Low): ");
        int priority = sc.nextInt();
        sc.nextLine();

        Reminder r = new Reminder(title, time, priority);
        reminderQueue.add(r);
        System.out.println(" Reminder added successfully!");
    }

    private void viewReminders() {
        if (reminderQueue.isEmpty()) {
            System.out.println(" No reminders available.");
            return;
        }

        System.out.println("\n All Reminders (sorted by priority):");
        for (Reminder r : reminderQueue) {
            System.out.println(r);
        }
    }

    private void getNextReminder() {
        Reminder next = reminderQueue.peek();
        if (next == null) {
            System.out.println(" No reminders available.");
        } else {
            System.out.println("⏭ Next Reminder: " + next);
        }
    }

    private void removeNextReminder() {
        Reminder removed = reminderQueue.poll();
        if (removed == null) {
            System.out.println(" No reminders to remove.");
        } else {
            System.out.println(" Removed Reminder: " + removed);
        }
    }
}
