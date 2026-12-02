
package edu.secourse.salonapp.services;

import edu.secourse.salonapp.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserService {

    private final List<User> users = new ArrayList<>();

    // CREATE: Creating a user
    public void createUser(User user) {
        users.add(user);
    }

    // READ: Getting a user by ID
    public User getUser(int userId) {

        for (User user : users) {
            if (user.getUserId() == userId) {
                return user;
            }
        }

        return null;
    }

    // UPDATE: Updating a user
    public void updateUser(int userId, User updatedUser) {

        for (User user : users) {
            if (user.getUserId() == userId) {

                int index = users.indexOf(user);

                users.set(index, updatedUser);

                return;
            }
        }
    }

    // DELETE: Removing a user
    public void deleteUser(int userId) {

        for (User user : users) {
            if (user.getUserId() == userId) {

                users.remove(user);

                return;
            }
        }
    }
}

