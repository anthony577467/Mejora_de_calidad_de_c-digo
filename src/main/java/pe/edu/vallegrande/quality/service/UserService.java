
package pe.edu.vallegrande.quality.service;

import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import jakarta.validation.Valid;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;
import java.util.*;

@Service
@Validated
public class UserService {

    private final UserRepository repository;
    private static final Comparator<User> NAME_COMPARATOR = 
        Comparator.comparing(User::getName, String.CASE_INSENSITIVE_ORDER);

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAll() {
        List<User> users = repository.getUsers();
        users.sort(NAME_COMPARATOR);
        return users;
    }

    public User create(@Valid User user) {
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }
        if (user.getAge() == null) {
            user.setAge(0);
        }
        return repository.save(user);
    }

    public Optional<User> find(String id) {
        return repository.findById(id);
    }

    public boolean remove(String id) {
        return repository.delete(id);
    }
}
