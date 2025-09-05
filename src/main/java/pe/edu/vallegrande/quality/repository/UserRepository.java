
package pe.edu.vallegrande.quality.repository;

import org.springframework.stereotype.Repository;
import pe.edu.vallegrande.quality.model.User;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class UserRepository {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    public List<User> getUsers() {
        return new ArrayList<>(users.values());
    }

    public User save(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    public boolean delete(String id) {
        return users.remove(id) != null;
    }
}
