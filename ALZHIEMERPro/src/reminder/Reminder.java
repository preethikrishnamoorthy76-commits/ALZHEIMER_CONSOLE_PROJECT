package reminder;

public class Reminder implements Comparable<Reminder> {
    private String title;
    private String time;  // e.g., "08:00 AM"
    private int priority; // lower number = higher priority

    public Reminder(String title, String time, int priority) {
        this.title = title;
        this.time = time;
        this.priority = priority;
    }

    public String getTitle() {
        return title;
    }

    public String getTime() {
        return time;
    }

    public int getPriority() {
        return priority;
    }

    @Override
    public int compareTo(Reminder other) {
        return Integer.compare(this.priority, other.priority);
    }

    @Override
    public String toString() {
        return "[Priority: " + priority + "] " + title + " at " + time;
    }
}
