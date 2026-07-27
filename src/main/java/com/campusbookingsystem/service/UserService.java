package com.campusbookingsystem.service;

import com.campusbookingsystem.exception.FileStorageException;
import com.campusbookingsystem.model.user.Admin;
import com.campusbookingsystem.model.user.Staff;
import com.campusbookingsystem.model.user.Student;
import com.campusbookingsystem.model.user.User;
import com.campusbookingsystem.model.enums.Role;
import com.campusbookingsystem.repository.UserRepository;
import com.campusbookingsystem.util.IDGenerator;
import com.campusbookingsystem.util.PasswordEncoder;

import java.util.List;
import java.util.Optional;

/**
 * Service responsible for managing users.
 */
public class UserService {

    private final UserRepository userRepository;

    public UserService() {
        this.userRepository = new UserRepository();
    }

    public List<User> getAllUsers() throws FileStorageException {
        return userRepository.findAll();
    }

    public Optional<User> findByUsername(String username) throws FileStorageException {
        return userRepository.findByUsername(username);
    }

    public void addUser(String fullName, String username, String email, String password, Role role) throws Exception {
        if (findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username already exists.");
        }

        String userId = IDGenerator.generateUserId();
        String encodedPassword = PasswordEncoder.encode(password);
        
        User newUser;
        switch (role) {
            case STUDENT:
                newUser = new Student(userId, username, encodedPassword, fullName, email);
                break;
            case STAFF:
                newUser = new Staff(userId, username, encodedPassword, fullName, email);
                break;
            case ADMIN:
                newUser = new Admin(userId, username, encodedPassword, fullName, email);
                break;
            default:
                throw new IllegalArgumentException("Invalid role");
        }
        
        userRepository.append(newUser);
    }

    public void updateUser(User updatedUser) throws FileStorageException {
        List<User> users = userRepository.findAll();
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUserId().equals(updatedUser.getUserId())) {
                users.set(i, updatedUser);
                break;
            }
        }
        userRepository.saveAll(users);
    }

    public void deleteUser(String userId) throws FileStorageException {
        List<User> users = userRepository.findAll();
        users.removeIf(u -> u.getUserId().equals(userId));
        userRepository.saveAll(users);
    }
}
