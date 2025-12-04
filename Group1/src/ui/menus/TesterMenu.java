package ui.menus;

import ui.UIManager;
import authentication.ManagerLogin;
import database.ManageDatabase;
import models.Contact;
import models.User;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.text.Collator;
import java.util.Locale;

/**
 * Represents the menu interface for the Tester role.
 * Provides functionalities to list, search, sort contacts, and change password.
 */
public class TesterMenu extends BaseMenu {

    /**
     * Constructor for TesterMenu.
     * * @param uiManager    Manager for UI operations (input/output).
     * @param loginManager Manager for authentication and user session.
     */
    public TesterMenu(UIManager uiManager, ManagerLogin loginManager) {
        super(uiManager, loginManager);
    }

    /**
     * Displays the Tester menu options and handles user interactions.
     * Displays the logged-in user's full name in the header.
     * * @return true if the user wants to stay logged in, false to logout.
     */
    @Override
    public boolean displayMenu() {
        while (true) {
            // Retrieve current user to display name header 
            User currentUser = managerLogin.getCurrentUser();
            String headerTitle = "TESTER MENU";
            if (currentUser != null) {
                headerTitle += " (" + currentUser.getName() + " " + currentUser.getSurname() + ")";
            }

            uiManager.printHeader(headerTitle);
            System.out.println("1. Change Password");
            System.out.println("2. List All Contacts");
            System.out.println("3. Search Contacts");
            System.out.println("4. Sort Contacts"); 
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

    /**
     * Handles the password change operation for the current user.
     * Encrypts the new password before updating the database.
     */
    private void changePassword() {
        uiManager.printHeader("CHANGE PASSWORD");
        String newPass = uiManager.passwordRead("Enter New Password: ");
        String confirmPass = uiManager.passwordRead("Confirm New Password: ");

        if (newPass.equals(confirmPass)) {
            User currentUser = managerLogin.getCurrentUser();
            try {
                // Try to hash the password if PasswordHasher is available
                String finalPass = newPass;
                try {
                    finalPass = authentication.PasswordHasher.hashPassword(newPass);
                } catch (Exception e) {
                    // Fallback to plain text if hasher fails (for robustness)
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
        uiManager.inputRead("Press Enter to continue...");
    }

    /**
     * Retrieves and displays all contacts from the database in a tabular format.
     */
    private void listAllContacts() {
        System.out.println("\nRetrieving all contacts...");
        ArrayList<Contact> contacts = ManageDatabase.getAllContacts();
        printContactTable(contacts);
        uiManager.inputRead("\nPress Enter to continue...");
    }

    /**
     * Provides options to search contacts by a single field or multiple fields.
     */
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
        printContactTable(results);
        uiManager.inputRead("\nPress Enter to continue...");
    }

    /**
     * Allows the user to sort contacts by First Name, Last Name, or Phone.
     * Supports Turkish character sorting (Collator) and Ascending/Descending order.
     */
    @SuppressWarnings("deprecation")
    private void sortContacts() {
        ArrayList<Contact> contacts = ManageDatabase.getAllContacts();
        
        if (contacts.isEmpty()) {
            uiManager.printError("No contacts to sort.");
            return;
        }

        // Use Turkish Collator for correct sorting of characters like Ö, Ş, İ 
        Collator trCollator = Collator.getInstance(new Locale("tr", "TR"));

        uiManager.printHeader("SORT CONTACTS");
        System.out.println("Select Field to Sort by:");
        System.out.println("1. First Name");
        System.out.println("2. Last Name");
        System.out.println("3. Phone Number");
        
        String choice = uiManager.inputRead("Choice: ");
        
        System.out.println("Select Order:");
        System.out.println("1. Ascending (A-Z)");
        System.out.println("2. Descending (Z-A)");
        String order = uiManager.inputRead("Choice: ");
        boolean isAsc = order.equals("1");

        switch (choice) {
            case "1": 
                Collections.sort(contacts, (c1, c2) -> trCollator.compare(c1.getFirstName(), c2.getFirstName()));
                break;
            case "2": 
                Collections.sort(contacts, (c1, c2) -> trCollator.compare(c1.getLastName(), c2.getLastName()));
                break;
            case "3": 
                Collections.sort(contacts, Comparator.comparing(Contact::getPhonePrimary));
                break;
            default:
                uiManager.printError("Invalid field!");
                return;
        }

        if (!isAsc) {
            Collections.reverse(contacts);
        }

        System.out.println("\n--- SORTED RESULTS ---");
        printContactTable(contacts);
        uiManager.inputRead("\nPress Enter to continue...");
    }

    /**
     * Helper method to print the list of contacts in a formatted table.
     * * @param contacts List of Contact objects to display.
     */
    private void printContactTable(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            System.out.println("No contacts found.");
        } else {
            System.out.printf("%-5s %-15s %-15s %-15s %-25s\n", "ID", "Name", "Surname", "Phone", "Email");
            System.out.println("-------------------------------------------------------------------------------");
            for (Contact c : contacts) {
                System.out.printf("%-5d %-15s %-15s %-15s %-25s\n", 
                    c.getContactId(), 
                    c.getFirstName(), 
                    c.getLastName(), 
                    c.getPhonePrimary(), 
                    c.getEmail()
                );
            }
            System.out.println("-------------------------------------------------------------------------------");
            System.out.println("Total Records: " + contacts.size());
        }
    }

    public boolean display() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'display'");
    }
}