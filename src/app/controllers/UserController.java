package app.controllers;

import app.models.User;
import app.services.UserService;

public class UserController {

      private final UserService service;

      public UserController(UserService service) {
          this.service = service;
      }

      public boolean addUser(User user) {
          return service.addUser(user);
      }

      public boolean updateUser(int id, String name, String email) {
          User updatedUser = new User(id, name, email);
         return service.updateUser(id,updatedUser);
      }

      public boolean deleteUser(int id) {
          return service.deleteUser(id);
      }

     public void getUserById(int id) {
        service.findUserById(id).ifPresentOrElse(
                u -> System.out.println("\nFound user: " + u.getId() + ": "
                         + u.getName() + ", " + u.getEmail()),
                () -> System.out.println("\nNo user found with that id."));
     }

     public void getUserByEmail(String email) {
          service.findUserByEmail(email).ifPresentOrElse(
                  u -> System.out.println("\nFound user: " + u.getId() + ": "
                          + u.getName() + ", " + u.getEmail()),
                  () -> System.out.println("\nNo user found with that email.")
          );
     }

     public void getAllUsers() {
         service.findAllUsers().ifPresentOrElse(
                 list -> {
                         System.out.println("Total users found: " + list.size());
                         list.forEach(u -> System.out.printf(
                                 "ID: %5d | Name: %-10s | Email: %s%n",
                                 u.getId(), u.getName(), u.getEmail()
                         ));},
                 () -> System.out.println("\nNo users found.")
         );
     }
}
