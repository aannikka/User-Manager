package app;

import app.controllers.UserController;
import app.models.User;
import app.repositories.UserRepository;
import app.services.UserService;

import java.util.Scanner;

public class Main {
    private final UserController userController;

    public Main() {
        UserRepository userRepository = new UserRepository();
        UserService userService = new UserService(userRepository);
        this.userController = new UserController(userService);
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.start();
    }

    public void start() {
        System.out.println("\nWelcome to UserManagement System");
        Scanner sc = new Scanner(System.in);
        boolean isWork = true;
        while (isWork) {
            System.out.println("\n1. Edit User List (Add/Update/Delete)");
            System.out.println("2. Find User by id");
            System.out.println("3. Find User by email");
            System.out.println("4. Show All Users");
            System.out.println("0. Exit");
            System.out.println("\nEnter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> showMenu(sc);
                case 2 -> {
                    System.out.println("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    userController.getUserById(id);
                }
                case 3 -> {
                    System.out.println("Enter email: ");
                    String email = sc.nextLine();
                    userController.getUserByEmail(email);
                }
                case 4 -> {
                    System.out.println("\nAll Users: ");
                    userController.getAllUsers();
                }
                case 0 -> {
                    isWork = false;
                    System.out.println("Bye!");
                }
                default -> System.out.println("\nWrong choice! Try again!");
            }
        }
    }


    public void showMenu(Scanner sc) {
        boolean isMenu = true;
        while (isMenu) {
            System.out.println("\nWhat you want to do with list?");
            System.out.println("1. Add User");
            System.out.println("2. Update User");
            System.out.println("3. Delete User");
            System.out.println("0. Exit");
            System.out.println("\nEnter your choice:");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> {
                    System.out.println("Enter id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter email: ");
                    String email = sc.nextLine();
                    boolean added = userController.addUser(new User(id, name, email));
                    System.out.println(added? "\nUser added!" : "\nID already taken!");
                }
                case 2 -> {
                    System.out.println("Enter id of user to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter new name: ");
                    String name = sc.nextLine();
                    System.out.println("Enter new email: ");
                    String email = sc.nextLine();
                    boolean updated = userController.updateUser(id, name, email);
                    System.out.println(updated ? "\nUpdated!" : "\nNot found!");
                }
                case 3 -> {
                    System.out.println("Enter id of user to delete: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    boolean deleted = userController.deleteUser(id);
                    System.out.println(deleted ? "\nDeleted!" : "\nNot found!");
                }
                case 0 -> isMenu = false;
                default -> System.out.println("\nWrong choice! Try again!");
            }
        }
    }
}
