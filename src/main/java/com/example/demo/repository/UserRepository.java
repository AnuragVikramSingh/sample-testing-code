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
            new User(8L, "Fiona Green", "fiona.green@example.com"),
            new User(9L, "George Clark", "george.clark@example.com"),
            new User(10L, "Hannah White", "hannah.white@example.com"),
            new User(11L, "Ivan Petrov", "ivan.petrov@example.com"),
            new User(12L, "Julia Roberts", "julia.roberts@example.com"),
            new User(13L, "Kevin Hart", "kevin.hart@example.com"),
            new User(14L, "Laura Palmer", "laura.palmer@example.com"),
            new User(15L, "Michael Scott", "michael.scott@example.com")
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
