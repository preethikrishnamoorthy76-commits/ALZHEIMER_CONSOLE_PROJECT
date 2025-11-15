
package services;

import abstractions.IUserService;
import models.User;
import repository.UserRepository;

public class UserService implements IUserService {
    private UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public boolean registerUser(User user) {
        return userRepo.registerUser(user);
    }

    @Override
    public boolean login(String username, String password) {
        User user = userRepo.login(username, password);
        if (user != null) {
            System.out.println("Login successful! Welcome, " + user.getFullName() + ".");
            return true;
        } else {
            System.out.println("Invalid username or password.");
            return false;
        }
    }
}
