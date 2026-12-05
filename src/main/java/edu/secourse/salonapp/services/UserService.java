package edu.secourse.salonapp.services;

import java.util.ArrayList;
import java.util.List;

import edu.secourse.salonapp.models.Admin;
import edu.secourse.salonapp.models.Customer;
import edu.secourse.salonapp.models.Stylist;
import edu.secourse.salonapp.models.User;

/** Manages the in-memory list of salon users. */
public class UserService {

    private final List<User> users = new ArrayList<>();
    private int nextId = 1;

    // CREATE: Creating a user
    private void createUser(User user) {
        user.setId("U" + nextId++);
        users.add(user);
    }

    public boolean createUser(String name, String email, String phone, String role) {
        if (checkUser(email, role)) {
            return false;
        }
        User user = switch (role) {
            case "customer" -> new Customer(name, email, phone);
            case "stylist" -> new Stylist(name, email, phone);
            case "admin" -> new Admin(name, email, phone);
            default -> throw new IllegalArgumentException("Invalid role.");
        };
        createUser(user);
        return true;
    }

    public boolean checkUser(String email, String role) {
        for (User user : users) {
            if (user.getEmail().equalsIgnoreCase(email.trim())
                    && user.getRole().equalsIgnoreCase(role)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkUserById(String id) {
        return getUser(id) != null;
    }

    // READ: Getting a user by ID
    /** {@return a snapshot of the current user list} */
    public List<User> getUsers() {
        return List.copyOf(users);
    }
    public User getUser(String userId) {

        for (User user : users) {
            if (user.getId().equals(userId)) {
                return user;
            }
        }

        return null;
    }

    public boolean updateUserName(String id, String name) {
        User user = getUser(id);
        if (user == null) {
            return false;
        }
        user.setName(name);
        return true;
    }

    public boolean updateUserEmail(String id, String email) {
        User user = getUser(id);
        if (user == null) {
            return false;
        }
        checkNewEmail(user, email);
        user.setEmail(email);
        return true;
    }

    public boolean updateUserPhone(String id, String phone) {
        User user = getUser(id);
        if (user == null) {
            return false;
        }
        user.setPhoneNumber(phone);
        return true;
    }

    // UPDATE: Updating a user
    public boolean updateUser(String userId, User updatedUser) {

        for (User user : users) {
            if (user.getId().equals(userId)) {
                checkNewEmail(user, updatedUser.getEmail());
                // Keep the same user object so existing appointments see the changes.
                user.setName(updatedUser.getName());
                user.setEmail(updatedUser.getEmail());
                user.setPhoneNumber(updatedUser.getPhoneNumber());
                return true;
            }
        }
        return false;
    }

    // DELETE: Removing a user
    public boolean deleteUser(String userId) {

        for (User user : users) {
            if (user.getId().equals(userId)) {

                users.remove(user);

                return true;
            }
        }
        return false;
    }

    private void checkNewEmail(User user, String email) {
        if (!user.getEmail().equalsIgnoreCase(email.trim()) && checkUser(email, user.getRole())) {
            throw new IllegalArgumentException("User with this email and role already exists.");
        }
    }
}