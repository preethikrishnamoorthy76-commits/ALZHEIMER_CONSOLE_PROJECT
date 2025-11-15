package models;

public class Activity {
    private String activityName;
    private String description;

    public Activity(String activityName, String description) {
        this.activityName = activityName;
        this.description = description;
    }

    public String getActivityName() { return activityName; }
    public String getDescription() { return description; }

    public void displayActivity() {
        System.out.println("Activity: " + activityName);
        System.out.println("Description: " + description);
    }
}

