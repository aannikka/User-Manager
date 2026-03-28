package app.repositories;

import app.models.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UserRepository {
    private final List<User> users = new ArrayList<>();
    private final String filePath = "users.txt";

    public UserRepository() {
        loadFromFile();
    }

    public void loadFromFile() {
        File file = new File(filePath);
        if (!file.exists()) return;
        users.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while((line = reader.readLine()) != null){
                String[] data = line.split(",");
                if(data.length == 3){
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String email = data[2];
                    users.add(new User(id, name, email));
                }
            }
        } catch (IOException e) {
            System.err.println("File not found or empty: " + e.getMessage());
        }
    }


    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for(User user : users){
                 writer.write(user.getId()+","+user.getName()+","+user.getEmail());
                 writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Ошибка при записи в файл: " + e.getMessage());
        }
    }

    public void addUser(User user) {
        users.add(user);
        saveToFile();
    }

    public boolean updateUser(int id, User updatedUser) {
       for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == id) {
                users.set(i, updatedUser);
                saveToFile();
                return true;
            }
       }
       return false;
    }

    public boolean deleteUser(int id) {
        boolean removed = users.removeIf(u->u.getId() == id);
        if (removed) {
           saveToFile();
        }
        return removed;
    }

    public Optional<User> findUserById (int id) {
      return users.stream()
              .filter(u->
                      u.getId() == id)
              .findFirst();
    }

    public Optional<User> findUserByEmail (String email) {
            return users.stream()
                    .filter(u ->
                            u.getEmail().equalsIgnoreCase(email))
                    .findFirst();
    }

    public Optional<List<User>> findAllUsers() {
       return users.isEmpty()? Optional.empty():Optional.of(new ArrayList<>(users));
    }
}
