
package abstractions;

import models.User;

public interface IUserService {
    boolean registerUser(User user);
    boolean login(String username, String password);
}
