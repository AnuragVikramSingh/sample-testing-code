package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepository {

    private final List<User> users = new ArrayList<>(List.of(
            new User(1L, "John Doe", "john.doe@example.com"),
            new User(2L, "Jane Smith", "jane.smith@example.com"),
            new User(3L, "Bob Johnson", "bob.johnson@example.com"),
            new User(4L, "Alice Williams", "alice.williams@example.com"),
            new User(5L, "Charlie Brown", "charlie.brown@example.com"),
            new User(6L, "Diana Prince", "diana.prince@example.com"),
            new User(7L, "Edward Norton", "edward.norton@example.com"),
            new User(8L, "Fiona Apple", "fiona.apple@example.com"),
            new User(9L, "George Lucas", "george.lucas@example.com"),
            new User(10L, "Hannah Montana", "hannah.montana@example.com"),
            new User(11L, "Alice Norton", "alice.norton@example.com"),
            new User(12L, "George Smith", "george.smith@example.com")
    ));

    public List<User> findAll() {
        return users;
    }

    public List<User> findAll(int page, int size) {
        int fromIndex = page * size;
        if (fromIndex >= users.size()) {
            return List.of();
        }
        int toIndex = Math.min(fromIndex + size, users.size());
        return users.subList(fromIndex, toIndex);
    }

    public int count() {
        return users.size();
    }

    public Optional<User> findById(Long id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public User save(User user) {
        System.out.println("Save user");
        users.add(user);
        return user;
    }

    public boolean deleteById(Long id) {
        return users.removeIf(user -> user.getId().equals(id));
    }

    public Optional<User> update(Long id, User updatedUser) {
        Optional<User> existingUser = findById(id);
        existingUser.ifPresent(user -> {
            if (updatedUser.getName() != null) {
                user.setName(updatedUser.getName());
            }
            if (updatedUser.getEmail() != null) {
                user.setEmail(updatedUser.getEmail());
            }
        });
        return existingUser;
    }
}
