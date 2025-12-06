package ui.menus;

import ui.UIManager;
import authentication.ManagerLogin;
import database.ManageDatabase;
import models.Contact;
import models.User;
import java.util.ArrayList;
import java.util.List;

public class TesterMenu extends BaseMenu {
    /**
     * 
     * @param uiManager manager
     * @param managerLogin manager
     */
    public TesterMenu(UIManager uiManager, ManagerLogin managerLogin) {
        super(uiManager, managerLogin);
    }

    @Override
    public boolean displayMenu() {
        while (true) {

            User currentUser = managerLogin.getCurrentUser();
            String headerTitle = "TESTER MENU";

            if (currentUser != null) {
                headerTitle += " (" + currentUser.getName() + " " + currentUser.getSurname() + ")";
            }

            uiManager.printHeader(headerTitle);
            System.out.println("1. Change Password");
            System.out.println("2. List All Contacts");
            System.out.println("3. Search Contacts");
            System.out.println("4. Sort Contacts (SQL)");
            System.out.println("0. Logout");

            String choice = uiManager.inputRead("Choice: ");

            switch (choice) {
                case "1":
                    changePassword();
                    break;
                case "2":
                    listAllContacts();
                    break;
                case "3":
                    searchContacts();
                    break;
                case "4":
                    sortContacts();
                    break;
                case "0":
                    System.out.println("Logging out...");
                    return false;
                default:
                    uiManager.printError("Invalid choice! Please try again.");
            }
        }
    }

    private void changePassword() {
        uiManager.printHeader("CHANGE PASSWORD");
        String newPass = uiManager.passwordRead("Enter New Password: ");
        String confirmPass = uiManager.passwordRead("Confirm New Password: ");

        if (newPass.equals(confirmPass)) {
            User currentUser = managerLogin.getCurrentUser();
            try {
                String finalPass = newPass;
                try {
                    finalPass = authentication.PasswordHasher.hashPassword(newPass);
                } catch (Exception e) {

                }

                boolean success = ManageDatabase.passwordChange(currentUser.getUserId(), finalPass);
                if (success) {
                    uiManager.printSuccess("Password changed successfully!");
                } else {
                    uiManager.printError("Failed to change password.");
                }
            } catch (Exception e) {
                uiManager.printError("An error occurred: " + e.getMessage());
            }
        } else {
            uiManager.printError("Passwords do not match!");
        }
        pause();
    }

    private void listAllContacts() {
        System.out.println("\nRetrieving all contacts...");
        ArrayList<Contact> contacts = ManageDatabase.getAllContacts();

        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            displayContacts(contacts);
        }
        pause();
    }

    private void searchContacts() {
        uiManager.printHeader("SEARCH CONTACTS");
        System.out.println("1. Search by Single Field (Name, Phone, etc.)");
        System.out.println("2. Search in All Fields (Multi-field)");
        System.out.println("0. Back");

        String choice = uiManager.inputRead("Choice: ");
        List<Contact> results = new ArrayList<>();

        if (choice.equals("1")) {
            System.out.println("\nSelect Field:");
            System.out.println("1. First Name");
            System.out.println("2. Last Name");
            System.out.println("3. Phone Number");
            System.out.println("4. Email");

            String fieldChoice = uiManager.inputRead("Select Number: ");
            String dbField = "";

            switch (fieldChoice) {
                case "1": dbField = "first_name"; break;
                case "2": dbField = "last_name"; break;
                case "3": dbField = "phone_primary"; break;
                case "4": dbField = "email"; break;
                default:
                    uiManager.printError("Invalid field!");
                    return;
            }
            String value = uiManager.inputRead("Enter search value: ");
            results = ManageDatabase.searchContacts(dbField, value);

        } else if (choice.equals("2")) {
            String query = uiManager.inputRead("Enter search term: ");
            results = ManageDatabase.searchContactsMultiField(query);

        } else if (choice.equals("0")) {
            return;
        } else {
            uiManager.printError("Invalid choice!");
            return;
        }

        System.out.println("\n--- SEARCH RESULTS ---");
        if (results.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            displayContacts(results);
        }
        pause();
    }

    private void sortContacts() {
        uiManager.printHeader("SORT CONTACTS (SQL)");
        System.out.println("Select Field to Sort by:");
        System.out.println("1. First Name");
        System.out.println("2. Last Name");
        System.out.println("3. Phone Number");

        String fieldChoice = uiManager.inputRead("Choice: ");
        String dbField = "first_name";
        String sortLabelAsc = "(A-Z)";
        String sortLabelDesc = "(Z-A)";

        switch (fieldChoice) {
            case "1":
                dbField = "first_name";
                break;
            case "2":
                dbField = "last_name";
                break;
            case "3":
                dbField = "phone_primary";

                sortLabelAsc = "(0-9)";
                sortLabelDesc = "(9-0)";
                break;
            default:
                uiManager.printError("Invalid field!");
                return;
        }

        System.out.println("Select Order:");

        System.out.println("1. Ascending " + sortLabelAsc);
        System.out.println("2. Descending " + sortLabelDesc);

        String orderChoice = uiManager.inputRead("Choice: ");
        boolean isAsc = orderChoice.equals("1");

        ArrayList<Contact> contacts = ManageDatabase.getContactsSorted(dbField, isAsc);

        System.out.println("\n--- SORTED RESULTS ---");
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            displayContacts(contacts);
        }
        pause();
    }
}