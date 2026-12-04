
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
    public User getUser(String userId) {

        for (User user : users) {
            if (userID != null && userID.equals(user.getID())) {
                return user;
            }
        }

        return null;
    }
    // READ: Getting all users
    public List<User> getAllUsers() {
        return new ArrayList<>(users);
    }


    // UPDATE: Updating a user
    public void updateUser(String userId, User updatedUser) {

        for (User user : users) {
            if (userId != null && userId.equals(user.getId())) {

                user.setName(updatedUser.getName());
                user.setEmail(updatedUser.getEmail());
                user.setPhoneNumber(updatedUser.getPhoneNumber());

                return;
            }
        }
    }

    // DELETE: Removing a user
    public void deleteUser(String userId) {

        for (User user : users) {
            if (userId != null && userId.equals(user.getId())) {

                users.remove(user);

                return;
            }
        }
    }
}

