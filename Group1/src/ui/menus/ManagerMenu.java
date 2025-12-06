package ui.menus;

import authentication.ManagerLogin;
import authentication.PasswordHasher;
import database.ManageDatabase;
import models.User;
import models.Contact;
import ui.UIManager;
import java.util.ArrayList;
import java.util.List;
import java.time.Period;
import java.time.LocalDate;

/**
 * ManagerMenu class handles the menu operations for Manager users.
 */

public class ManagerMenu extends BaseMenu {
    /**
     * 
     * @param uiManager manager
     * @param managerLogin manager
     */
    public ManagerMenu(UIManager uiManager, ManagerLogin managerLogin) {
        super(uiManager, managerLogin);
    }

    @Override
    public boolean displayMenu() {
        return display();
    }

    public boolean display() {
        uiManager.BirdAnimation();

        while (true) {
            uiManager.clearScreen();

            User currentUser = managerLogin.getCurrentUser();

            uiManager.printHeader("Manager Menu");
            if (currentUser != null) {
                uiManager.printSuccess("Logged in as: " + currentUser.getUsername() );
            }

            System.out.println("1. Contact Statistics");
            System.out.println("2. List Users"); 
            System.out.println("3. View Detailss");
            System.out.println("4. Add User");
            System.out.println("5. Update User");
            System.out.println("6. Delete User");
            System.out.println("7. Change Password");
            System.out.println("8. Logout");

            String choiceStr = uiManager.inputRead("Please select an option (1-8): ");
            int choice = parseIntSafe(choiceStr, -1);

            switch (choice) {
                case 1:
                    displayContactStatistics();
                    break;
                case 2:
                    listUsers();
                    break;
                case 3:
                    viewUserDetails();
                    break;
                case 4:
                    addUser();
                    break;
                case 5:
                    updateUser();
                    break;
                case 6:
                    deleteUser();
                    break;
                case 7:
                    changePassword();
                    break;
                case 8:
                    managerLogin.logout();
                    uiManager.printSuccess("Logged out successfully.");
                    return false;
                default:
                    uiManager.printError("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Displays statistics about contacts in the system.
     */
    private void displayContactStatistics() {
        uiManager.clearScreen();
        uiManager.printHeader("Contact Statistics");

        List<Contact> contacts = ManageDatabase.getAllContacts();

        if (contacts.isEmpty()) {
            uiManager.printInfo("No contacts available to display statistics.");
            pause();
            return;
        }

        int totalContacts = contacts.size();
        System.out.println("Total Contacts: " + totalContacts);

        int withLinkedin = 0;
        int withoutLinkedin = 0;
        for (Contact contact : contacts) {
            if (contact.getLinkedinUrl() != null && !contact.getLinkedinUrl().isEmpty()) {
                withLinkedin++;
            } else {
                withoutLinkedin++;
            }
        }

        System.out.println("Contacts with LinkedIn: " + withLinkedin);
        System.out.println("Contacts without LinkedIn: " + withoutLinkedin);

        System.out.println("Age Statistics:");
        Contact oldest = null;
        Contact youngest = null;
        int totalAge = 0;
        int contactsWithBirthdate = 0;

        for (Contact contact : contacts) {
            if (contact.getBirthDate() != null) {
                contactsWithBirthdate++;
                int age = calculateAge(contact.getBirthDate());
                totalAge += age;

                if (oldest == null || age > calculateAge(oldest.getBirthDate())) {
                    oldest = contact;
                }
                if (youngest == null || age < calculateAge(youngest.getBirthDate())) {
                    youngest = contact;
                }
            }
        }

        if (contactsWithBirthdate > 0) {
            double averageAge = (double) totalAge / contactsWithBirthdate;
            System.out.printf("Contacts with Birthdate: %d%n", contactsWithBirthdate);
            System.out.printf("Average Age: %.2f years%n", averageAge);

            if (oldest != null) {
                System.out.println("Oldest Contact: " + oldest.getFirstName() + " " + oldest.getLastName() + " (" + calculateAge(oldest.getBirthDate()) + " years)");
            }
            if (youngest != null) {
                System.out.println("Youngest Contact: " + youngest.getFirstName() + " " + youngest.getLastName() + " (" + calculateAge(youngest.getBirthDate()) + " years)");
            }
        } else {
            System.out.println("No contacts with birthdate information available.");
        }

        System.out.println();
        System.out.println("NAME DUPLICATES:");
        showNameDuplicates(contacts);

        pause();
    }

    private int calculateAge(LocalDate birthdate) {
        if (birthdate == null) {
            return 0;
        }
        return Period.between(birthdate, LocalDate.now()).getYears();
    }

    private void showNameDuplicates(List<Contact> contacts) {
        java.util.Map<String, Integer> firstnameCount = new java.util.HashMap<>();
        java.util.Map<String, Integer> lastnameCount = new java.util.HashMap<>();

        for (Contact contact : contacts) {
            if (contact.getFirstName() != null) {
                firstnameCount.put(contact.getFirstName(), firstnameCount.getOrDefault(contact.getFirstName(), 0) + 1);
            }
            if (contact.getLastName() != null) {
                lastnameCount.put(contact.getLastName(), lastnameCount.getOrDefault(contact.getLastName(), 0) + 1);
            }
        }

        System.out.println("First Names with Multiple Occurrences:");
        boolean duplicates = false;
        for (java.util.Map.Entry<String, Integer> entry : firstnameCount.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("- " + entry.getKey() + ": " + entry.getValue() + " occurrences");
                duplicates = true;
            }
        }
        if (!duplicates) {
            System.out.println("No duplicate first names found.");
        }
    }

    /**
     * Lists all users in the system.
     */

    private void listUsers() {
        uiManager.clearScreen();
        uiManager.printHeader("List of Users");

        List<User> users = ManageDatabase.getUsers();

        if (users.isEmpty()) {
            uiManager.printInfo("No users found in the system.");
        } else {
            displayUsers(users);
        }

        pause();
    }

    /**
     * Displays detailed information of a specific user.
     */

    private void viewUserDetails() {
        uiManager.clearScreen();
        uiManager.printHeader("View User Details");

        String username = uiManager.inputRead("Enter User ID to view");
        int userId = parseIntSafe(username, -1);

        if (userId <= 0) {
            uiManager.printError("Invalid User ID.");
            pause();
            return;
        }

        List<User> users = ManageDatabase.getUsers();
        User userToView = null;
        for (User user : users) {
            if (user.getUserId() == userId) {
                userToView = user;
                break;
            }   
        }

        if (userToView == null) {
            uiManager.printError("User not found.");
        } else {
            displayUserDetails(userToView);
        }

        pause();
    }

    /**
     * The user whose details are to be displayed.
     */

    private void addUser() {
        uiManager.clearScreen();
        uiManager.printHeader("Add New User");

        System.out.println("You can add multiple users");

        int addedCount = 0;
        while (true) {
            String username = uiManager.inputRead("Enter Username: ");
            if (username.isEmpty()) {
                break;
            }

            if (ManageDatabase.getUser(username) != null) {
                uiManager.printError("Username already exists. Please choose a different username.");
                continue;
            }

            String password = uiManager.passwordRead("Enter Password: ");
            String confirmPassword = uiManager.passwordRead("Confirm Password: ");

            if (!password.equals(confirmPassword)) {
                uiManager.printError("Passwords do not match. Please try again.");
                continue;
            }

            String name = uiManager.inputRead("Enter Full Name: ");
            if (name.isEmpty()) {
                uiManager.printError("Name cannot be empty.");
                continue;
            }

            String surname = uiManager.inputRead("Enter Surname: ");
            if (surname.isEmpty()) {
                uiManager.printError("Surname cannot be empty.");
                continue;
            }

            System.out.println("Select Role:");
            System.out.println("1. Tester");
            System.out.println("2. Junior Developer");
            System.out.println("3. Senior Developer");
            System.out.println("4. Manager");

            String roleChoice = uiManager.inputRead("Enter choice (1-4): ");
            String role;
            switch (roleChoice) {
                case "1":
                    role = "Tester";
                    break;
                case "2":
                    role = "Junior Developer";
                    break;
                case "3":
                    role = "Senior Developer";
                    break;
                case "4":
                    role = "Manager";
                    break;
                default:
                    uiManager.printError("Invalid role choice. Please try again.");
                    continue;
            }  

            String hashedPassword = PasswordHasher.hashPassword(password);
            User newUser = new User(username, hashedPassword, name, surname, role);
            boolean success = ManageDatabase.userAdd(newUser);

            if (success) {
                uiManager.printSuccess("User '" + username + "' added successfully.");
                addedCount++;
            } else {
                uiManager.printError("Failed to add user. Please try again.");
            }

            String addAnother = uiManager.inputRead("Do you want to add another user? (y/n): ");
            if (!addAnother.equalsIgnoreCase("y")) {
                break;
            }
            uiManager.clearScreen();
            uiManager.printHeader("Add New User");
        }

        if (addedCount > 0) {
            uiManager.printSuccess(addedCount + " user(s) added successfully.");
        }
        pause();
    }

    /**
     * The user whose details are to be displayed.
     */ 

    private void updateUser() {
        uiManager.clearScreen();
        uiManager.printHeader("Update User");

        String id = uiManager.inputRead("Enter User ID to update");
        int userId = parseIntSafe(id, -1);

        if (userId <= 0) {
            uiManager.printError("Invalid User ID.");
            pause();
            return;
        }

        List<User> users = ManageDatabase.getUsers();
        User userToUpdate = null;
        for (User user : users) {
            if (user.getUserId() == userId) {
                userToUpdate = user;
                break;
            }   
        }

        if (userToUpdate == null) {
            uiManager.printError("User not found.");
            pause();
            return;
        }

        uiManager.printSuccess("Current user information:");
        displayUserDetails(userToUpdate);
        System.out.println();
        uiManager.printSuccess("Press Enter");

        String newUserName = uiManager.inputRead("Username (" + userToUpdate.getUsername() + "): ");
        String newName = uiManager.inputRead("Name (" + userToUpdate.getName() + "): ");
        String newSurname = uiManager.inputRead("Surname (" + userToUpdate.getSurname() + "): ");

        System.out.println("Select Role:");
        System.out.println("1. Tester");
        System.out.println("2. Junior Developer");
        System.out.println("3. Senior Developer");
        System.out.println("4. Manager");

        String roleChoice = uiManager.inputRead("Enter choice (1-4) [" + userToUpdate.getRole() + "]: ");
        String newRole = userToUpdate.getRole();

        if(!roleChoice.isEmpty()) {
            switch (roleChoice) {
                case "1":
                    newRole = "Tester";
                    break;
                case "2":
                    newRole = "Junior Developer";
                    break;
                case "3":
                    newRole = "Senior Developer";
                    break;
                case "4":
                    newRole = "Manager";
                    break;
                default:
                    uiManager.printError("Invalid role choice. Keeping existing role.");
            }  
        }

        String updatedUsername = newUserName.isEmpty() ? userToUpdate.getUsername() : newUserName;
        String updatedName = newName.isEmpty() ? userToUpdate.getName() : newName;
        String updatedSurname = newSurname.isEmpty() ? userToUpdate.getSurname() : newSurname;

        if (!newUserName.isEmpty() && !newUserName.equals(userToUpdate.getUsername()) && ManageDatabase.getUser(newUserName) != null) {
            uiManager.printError("Username already exists. Update aborted.");
            pause();
            return;
        }

        userToUpdate.setUsername(updatedUsername);
        userToUpdate.setName(updatedName);
        userToUpdate.setSurname(updatedSurname);
        userToUpdate.setRole(newRole);

        boolean success = ManageDatabase.userUpdate(userToUpdate);

        if (success) {
            uiManager.printSuccess("User updated successfully.");
        } else {
            uiManager.printError("Failed to update user.");
        }
        pause();
    }

    /**
     * The user whose details are to be displayed.
     */

    private void deleteUser() {
        uiManager.clearScreen();
        uiManager.printHeader("Delete User");

        uiManager.printInfo("Enter User ID to delete");
        String id = uiManager.inputRead("User ID: ");

        if (id.isEmpty()) {
            uiManager.printError("User ID cannot be empty.");
            pause();
            return;
        }

        String[] ids = id.split(",");
        List<Integer> userIdsToDelete = new ArrayList<>();
        for (String idStr : ids) {
            int userId = parseIntSafe(idStr.trim(), -1);
            if (userId > 0) {
                userIdsToDelete.add(userId);
            }
        }

        if (userIdsToDelete.isEmpty()) {
            uiManager.printError("No valid User IDs provided.");
            pause();
            return;
        }

        System.out.println("Users to be deleted:");
        List<User> users = ManageDatabase.getUsers();
        for (int userId : userIdsToDelete) {
            for (User user : users) {
                if (user.getUserId() == userId) {
                    System.out.println("- " + user.getName() + " " + user.getSurname() + " " + user.getUsername());
                    break;
                }
            }
        }

        String confirmation = uiManager.inputRead("Are you sure you want to delete the above user(s)? (y/n): ");
        if (!confirmation.equalsIgnoreCase("y")) {
            uiManager.printInfo("Deletion cancelled.");
            pause();
            return;
        }

        int deletedCount = 0;
        for (int userId : userIdsToDelete) {    
            boolean success = ManageDatabase.userDelete(userId);
            if (success) {
                uiManager.printSuccess("User with ID " + userId + " deleted successfully.");
                deletedCount++;
            } else {
                uiManager.printError("Failed to delete user with ID: " + userId);
            }
        }

        if (deletedCount > 0) {
            uiManager.printInfo(confirmation + " " + deletedCount + " user(s) deleted successfully.");
        }
        pause();
    }

    /**
     * Changes the password of the currently logged-in user.
     */

    private void changePassword() {
        uiManager.clearScreen();
        uiManager.printHeader("Change Password");

        User currentUser = managerLogin.getCurrentUser();
        if (currentUser == null) {
            uiManager.printError("No user is currently logged in.");
            pause();
            return;
        }

        String currentPassword = uiManager.passwordRead("Enter Current Password: ");
        String hashedCurrentPassword = PasswordHasher.hashPassword(currentPassword);

        if (!hashedCurrentPassword.equals(currentUser.getPasswordHash())) {
            uiManager.printError("Current password is incorrect.");
            pause();
            return;
        }

        String newPassword = uiManager.passwordRead("Enter New Password: ");
        String confirmNewPassword = uiManager.passwordRead("Confirm New Password: ");

        if (!newPassword.equals(confirmNewPassword)) {
            uiManager.printError("New passwords do not match.");
            pause();
            return;
        }

        String hashedNewPassword = PasswordHasher.hashPassword(newPassword);
        boolean success = ManageDatabase.passwordChange(currentUser.getUserId(), hashedNewPassword);

        
        if (success) {
            uiManager.printSuccess("Password changed successfully.");
        } else {
            uiManager.printError("Failed to change password.");
        }
        pause();
    }

    private int parseIntSafe(String input, int defaultValue) {
        try {
            return Integer.parseInt(input);
        } catch (Exception e) {
            return defaultValue;
        }
    }
}