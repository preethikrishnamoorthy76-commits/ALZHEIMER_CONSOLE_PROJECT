
package abstractions;

public interface IActivityService {
    void showAllActivities();
    void performActivity(String username, int activityChoice);
    void showProgress(String username);
    void listActivities();
}
