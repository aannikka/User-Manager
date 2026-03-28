package app.services;

import app.models.User;
import app.repositories.UserRepository;

import java.util.List;
import java.util.Optional;

public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public boolean addUser(User user) {
        if (repository.findUserById(user.getId()).isEmpty()) {
            repository.addUser(user);
            return true;
        }
        return false;
    }

    public boolean updateUser(int id, User user) {
        return repository.updateUser(id, user);
    }

    public boolean deleteUser(int id) {
        return repository.deleteUser(id);
    }

    public Optional<User> findUserById (int id) {
        return repository.findUserById(id);
    }

    public Optional<User> findUserByEmail (String email) {
         return repository.findUserByEmail(email);
    }

    public Optional<List<User>> findAllUsers() {
       return repository.findAllUsers();
    }
}