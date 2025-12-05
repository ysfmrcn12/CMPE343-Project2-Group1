package ui.menus;

import models.Contact;
import models.User;
import ui.UIManager;
import database.ManageDatabase;
import authentication.ManagerLogin;
import authentication.PasswordHasher;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.ArrayList;

/**
 * SeniorDeveloperMenu class handles the menu operations for Senior Developer users.
 */
public class SeniorDeveloperMenu extends BaseMenu {

    public SeniorDeveloperMenu(UIManager uiManager, ManagerLogin loginManager) {
        super(uiManager, loginManager);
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

            uiManager.printHeader("SENIOR DEVELOPER MENU");
            if (currentUser != null) {
                uiManager.printInfo("Logged in as: " + currentUser.getName() + " " + currentUser.getSurname() + " (" + currentUser.getRole() + ")");
            }

            System.out.println();
            System.out.println("1. List All Contacts");
            System.out.println("2. Search contacts"); 
            System.out.println("3. Sort Contacts");   
            System.out.println("4. Update Contact");
            System.out.println("5. Add Contacts");
            System.out.println("6. Delete Contacts");
            System.out.println("7. Change Password");
            System.out.println("8. Logout");
            
            String choiceStr = uiManager.inputRead("Select an option (1-8): ");
            int choice = parseIntSafe(choiceStr, -1);

            switch (choice) {
                case 1:
                    listAllContacts();
                    break;
                case 2:
                    searchContacts();
                    break;
                case 3:
                    sortContacts();
                    break;
                case 4:
                    updateContact();
                    break;
                case 5:
                    addContact();
                    break;
                case 6:
                    deleteContact();
                    break;
                case 7:
                    changePassword();
                    break;
                case 8:
                    uiManager.printInfo("Logging out...");
                    pause();
                    return false;
                default:
                    uiManager.printError("Invalid option. Please select a number between 1 and 8.");
                    pause();        
            }
        }
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */

    private void listAllContacts() {
        uiManager.clearScreen();
        uiManager.printHeader("LIST ALL CONTACTS");

        List<Contact> contacts = ManageDatabase.getContacts(0);

        if (contacts.isEmpty()) {
            uiManager.printInfo("No contacts found.");
        } else {
            printContacts(contacts);
        }

        pause();
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */

    private void searchContacts() {
        while (true) {
            uiManager.clearScreen();
            uiManager.printHeader("SEARCH CONTACTS");

            System.out.println("1- Search by First Name:");
            System.out.println("2- Search by Last Name:");
            System.out.println("3- Search by Nickname:");
            System.out.println("4- Search by Email:");
            System.out.println("5- Search by Phone:");
            System.out.println("-------------------------------");
            System.out.println("6- First Name + Birth Month");
            System.out.println("7- Phone Substring + Email Substring");
            System.out.println("8- Last Name + Has LinkedIn URL");
            System.out.println("9- First Name + Last Name");
            System.out.println("10- Birth Year + Email Domain");
            System.out.println("-------------------------------");
            System.out.println("11- Return to Main Menu");

            String choiceStr = uiManager.inputRead("Select a search option (1-11): ");
            int choice = parseIntSafe(choiceStr, -1);

            switch (choice) {
                case 1:
                    searchByFirstName();
                    break;
                case 2:
                    searchByLastName();
                    break;
                case 3:
                    searchByNickname();
                    break;
                case 4:
                    searchByEmail();
                    break;
                case 5:
                    searchByPhone();
                    break;
                case 6:
                    searchByFirstNameAndBirthMonth();
                    break;
                case 7:
                    searchByPhoneAndEmailSubstring();
                    break;
                case 8:
                    searchByLastNameAndLinkedIn();
                    break;
                case 9:
                    searchByFirstAndLastName();
                    break;
                case 10:
                    searchByBirthYearAndEmailDomain();
                    break;
                case 11:
                    return;
                default:
                    uiManager.printError("Invalid option. Please select a number between 1 and 11.");
                    pause();
            }
        }
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */

    private void searchByFirstName() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY FIRST NAME");

        String firstName = uiManager.inputRead("Enter First Name to search: ").trim();
        List<Contact> results = ManageDatabase.searchByFirstName(firstName);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByLastName() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY LAST NAME");

        String lastName = uiManager.inputRead("Enter Last Name to search: ").trim();
        List<Contact> results = ManageDatabase.searchByLastName(lastName);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByNickname() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY NICKNAME");

        String nickname = uiManager.inputRead("Enter Nickname to search: ").trim();
        List<Contact> results = ManageDatabase.searchByNickname(nickname);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByEmail() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY EMAIL");

        String email = uiManager.inputRead("Enter Email to search: ").trim();
        List<Contact> results = ManageDatabase.searchByEmail(email);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByPhone() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY PHONE");

        String phone = uiManager.inputRead("Enter Phone to search: ").trim();
        List<Contact> results = ManageDatabase.searchByPhone(phone);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByFirstNameAndBirthMonth() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY FIRST NAME AND BIRTH MONTH");

        String firstName = uiManager.inputRead("Enter First Name: ").trim();
        String monthStr = uiManager.inputRead("Enter Birth Month (1-12): ").trim();
        int month = parseIntSafe(monthStr, -1);

        if (month < 1 || month > 12) {
            uiManager.printError("Invalid month. Please enter a number between 1 and 12.");
            pause();
            return;
        }

        List<Contact> results = ManageDatabase.searchByFirstNameAndBirthMonth(firstName, month);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByPhoneAndEmailSubstring() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY PHONE SUBSTRING AND EMAIL SUBSTRING");

        String phoneSubstring = uiManager.inputRead("Enter Phone Substring: ").trim();
        String emailSubstring = uiManager.inputRead("Enter Email Substring: ").trim();

        List<Contact> results = ManageDatabase.searchByPhoneAndEmail(phoneSubstring, emailSubstring);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByLastNameAndLinkedIn() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY LAST NAME AND LINKEDIN URL");

        String lastName = uiManager.inputRead("Enter Last Name: ").trim();

        List<Contact> results = ManageDatabase.searchByLastNameWithLinkedIn(lastName);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */ 
    private void searchByFirstAndLastName() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY FIRST NAME AND LAST NAME");

        String firstName = uiManager.inputRead("Enter First Name: ").trim();
        String lastName = uiManager.inputRead("Enter Last Name: ").trim();

        List<Contact> results = ManageDatabase.searchByFirstAndLastName(firstName, lastName);
        displaySearchResults(results);
    }
/**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */
    private void searchByBirthYearAndEmailDomain() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY BIRTH YEAR AND EMAIL DOMAIN");

        String yearStr = uiManager.inputRead("Enter Birth Year (e.g., 1990): ").trim();
        int year = parseIntSafe(yearStr, -1);
        String emailDomain = uiManager.inputRead("Enter Email Domain (e.g., gmail.com): ").trim();

        if (year < 1900 || year > LocalDate.now().getYear()) {
            uiManager.printError("Invalid year. Please enter a valid birth year.");
            pause();
            return;
        }

        List<Contact> results = ManageDatabase.searchByBirthYearAndEmailDomain(year, emailDomain);
        displaySearchResults(results);
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */
    private void displaySearchResults(List<Contact> results) {
        if (results.isEmpty()) {
            uiManager.printInfo("No contacts found matching the criteria.");
        } else {
            printContacts(results);
        }
        pause();
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */
    private void sortContacts() {
        uiManager.clearScreen();
        uiManager.printHeader("SORT CONTACTS");

        System.out.println("1- Sort by First Name (A-Z)");
        System.out.println("2- Sort by Last Name (A-Z)");
        System.out.println("3- Sort by Birthdate (Oldest to Newest)");
        System.out.println("4- Sort by Phone(primary) (0-9)");
        System.out.println("5- Sort by Email");

        String choiceStr = uiManager.inputRead("Select a sorting option (1-5): ");
        int choice = parseIntSafe(choiceStr, -1);

        String field;
        switch (choice) {
            case 1:
                field = "first_name";
                break;
            case 2:
                field = "last_name";
                break;
            case 3:
                field = "birthdate";
                break;
            case 4:
                field = "phone_primary";
                break;
            case 5:
                field = "email";
                break;
            default:
                uiManager.printError("Invalid option. Please select a number between 1 and 5.");
                pause();
                return;
        }

        String order = uiManager.inputRead("Enter order (asc/desc): ").trim().toLowerCase();
        boolean ascending = !order.equalsIgnoreCase("D");

        List<Contact> sortedContacts = ManageDatabase.sortContacts(field, ascending);
        if(sortedContacts.isEmpty()) {
            uiManager.printInfo("No contacts found to sort.");
        } else {
            printContacts(sortedContacts);
        }
        pause();
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */
    private void updateContact() {
        uiManager.clearScreen();
        uiManager.printHeader("UPDATE CONTACT");

        String contactIdStr = uiManager.inputRead("Enter Contact ID to update: ").trim();
        int contactId = parseIntSafe(contactIdStr, -1);

        if (contactId <= 0) {
            uiManager.printError("Contact with ID " + contactId + " not found.");
            pause();
            return;
        }

        Contact contact = ManageDatabase.getContactById(contactId);
        if (contact == null) {
            uiManager.printError("Contact with ID " + contactId + " not found.");
            pause();
            return;
        }

        uiManager.printSuccess("Current contact information:");
        printContact(contact);
        System.out.println();
        uiManager.printInfo("Press Enter to keep value.");

        String newFirstName = uiManager.inputRead("First Name [" + nullSafe(contact.getFirstName()) + "]: ").trim();
        String newMiddleName = uiManager.inputRead("Middle Name [" + nullSafe(contact.getMiddleName()) + "]: ").trim();
        String newLastName = uiManager.inputRead("Last Name [" + nullSafe(contact.getLastName()) + "]: ").trim();
        String newNickname = uiManager.inputRead("Nickname [" + nullSafe(contact.getNickname()) + "]: ").trim();
        String newPhonePrimary = uiManager.inputRead("Phone Primary [" + nullSafe(contact.getPhonePrimary()) + "]: ").trim();
        String newPhoneSecondary = uiManager.inputRead("Phone Secondary [" + nullSafe(contact.getPhoneSecondary()) + "]: ").trim();
        String newEmail = uiManager.inputRead("Email [" + nullSafe(contact.getEmail()) + "]: ").trim();
        String newLinkedin = uiManager.inputRead("LinkedIn URL [" + nullSafe(contact.getLinkedinUrl()) + "]: ").trim();
        String newBirthdateStr = uiManager.inputRead("Birthdate (YYYY-MM-DD) [" + (contact.getBirthDate() != null ? contact.getBirthDate().toString() : "yyyy-MM-dd or empty") + "]: ").trim();

        String firstName = newFirstName.isEmpty() ? contact.getFirstName() : newFirstName;
        String middleName = newMiddleName.isEmpty() ? contact.getMiddleName() : newMiddleName;
        String lastName = newLastName.isEmpty() ? contact.getLastName() : newLastName;
        String nickname = newNickname.isEmpty() ? contact.getNickname() : newNickname;
        String phonePrimary = newPhonePrimary.isEmpty() ? contact.getPhonePrimary() : newPhonePrimary;
        String phoneSecondary = newPhoneSecondary.isEmpty() ? contact.getPhoneSecondary() : newPhoneSecondary;
        String email = newEmail.isEmpty() ? contact.getEmail() : newEmail;
        String linkedin = newLinkedin.isEmpty() ? contact.getLinkedinUrl() : newLinkedin;

        LocalDate birthdate = contact.getBirthDate();
        if (!newBirthdateStr.isEmpty()) {
            try {
                birthdate = LocalDate.parse(newBirthdateStr);
            } catch (DateTimeParseException e) {
                uiManager.printError("Invalid date format. Please use YYYY-MM-DD.");
            }
        }

        boolean updated = ManageDatabase.updateContactBasicInfo(contactId, firstName, middleName, lastName, nickname, phonePrimary, phoneSecondary, email, linkedin, birthdate);

        if (updated) {
            uiManager.printSuccess("Contact updated successfully.");
        } else {
            uiManager.printError("Failed to update contact.");
        }
        pause();
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */
    private void addContact() {
        uiManager.clearScreen();
        uiManager.printHeader("ADD NEW CONTACT");

        uiManager.printInfo("You can add multiple contacts.");

        int addedCount = 0;
        while (true) {
            String firstName = uiManager.inputRead("First Name: ").trim();
            if (firstName.isEmpty()) {
                break;
            }
            String middleName = uiManager.inputRead("Middle Name: ").trim();
            String lastName = uiManager.inputRead("Last Name: ").trim();
            String nickname = uiManager.inputRead("Nickname: ").trim();
            String phonePrimary = uiManager.inputRead("Phone Primary: ").trim();
            String phoneSecondary = uiManager.inputRead("Phone Secondary: ").trim();
            String email = uiManager.inputRead("Email: ").trim();
            String linkedin = uiManager.inputRead("LinkedIn URL: ").trim();
            String birthdateStr = uiManager.inputRead("Birthdate (YYYY-MM-DD): ").trim();

            LocalDate birthdate = null;
            if (!birthdateStr.isEmpty()) {
                try {
                    birthdate = LocalDate.parse(birthdateStr);
                    if (birthdate.isAfter(LocalDate.now())) {
                        uiManager.printError("Birthdate cannot be in the future.");
                        continue;
                    }
                } catch (DateTimeParseException e) {
                    uiManager.printError("Invalid date format. Please use YYYY-MM-DD.");
                }
            }

            Contact newContact = new Contact(0, firstName, middleName, lastName, nickname, phonePrimary, phoneSecondary, email, linkedin, birthdate, null, null);
            boolean added = ManageDatabase.contactAdd(newContact);
            if (added) {
                uiManager.printSuccess("Contact added: " + firstName + " " + lastName);
                addedCount++;
            } else {
                uiManager.printError("Failed to add contact: " + firstName + " " + lastName);
            }

            String more = uiManager.inputRead("Add another contact? (Y/N): ");
            if (!more.equalsIgnoreCase("Y")) {
                break;
            }

            uiManager.printInfo(addedCount + " contacts added.");
            pause();
        }
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */

    private void deleteContact() {
        uiManager.clearScreen();
        uiManager.printHeader("DELETE CONTACT");

        uiManager.printInfo("Enter the Contact ID");
        String contactIdStr = uiManager.inputRead("ID's").trim();
        if (contactIdStr.isEmpty()) {
            uiManager.printError("No Contact ID entered.");
            pause();
            return;
        }

        String[] idStrings = contactIdStr.split(",");
        List<Integer> contactIds = new ArrayList<>();
        for (String idStr : idStrings) {
            int id = parseIntSafe(idStr.trim(), -1);
            if (id > 0) {
                contactIds.add(id);
            }

            if (contactIds.isEmpty()) {
                uiManager.printError("No valid Contact IDs entered.");
                pause();
                return;
            }

            int deletedCount = 0;
            for (int ids : contactIds) {
                boolean deleted = ManageDatabase.contactDelete(ids);
                if (deleted) {
                    uiManager.printSuccess("Deleted contact with ID: " + ids);
                    deletedCount++;
                } else {
                    uiManager.printError("Failed to delete contact with ID: " + ids);
                }
            }
            uiManager.printInfo(deletedCount + " contacts deleted.");
            pause();
        }
    }

    /**
     * @param str The string to parse.
     * @param defaultValue The default value to return if parsing fails.
     */
    private void changePassword() {
        uiManager.clearScreen();
        uiManager.printHeader("CHANGE PASSWORD");
        
        User currentUser = managerLogin.getCurrentUser();
        if (currentUser == null) {
            uiManager.printError("No user is currently logged in.");
            pause();
            return;
        }

        String currentPassword = uiManager.passwordRead("Enter current password: ");

        if (!PasswordHasher.verifyPassword(currentPassword, currentUser.getPasswordHash())) {
            uiManager.printError("Current password is incorrect.");
            pause();
            return;
        }

        String newPassword = uiManager.passwordRead("Enter new password: ");
        String confirmPassword = uiManager.passwordRead("Confirm new password: ");

        if (!newPassword.equals(confirmPassword)) {
            uiManager.printError("New password and confirmation do not match.");
            pause();
            return;
        }

        String newHashedPassword = PasswordHasher.hashPassword(newPassword);
        boolean updated = ManageDatabase.passwordChange(currentUser.getUserId(), newHashedPassword);
        if (updated) {
            uiManager.printSuccess("Password changed successfully.");
        } else {
            uiManager.printError("Failed to change password.");
        }
        pause();
    }

    private int parseIntSafe(String str, int defaultValue) {
        try {
            return Integer.parseInt(str.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private String nullSafe(String str) {
        return str == null ? "" : str;
    }

    private void printContacts(List<Contact> contacts) {
        System.out.printf("%-5s %-15s %-15s %-15s %-15s %-25s %-12s%n", "ID", "First Name", "Last Name", "Nickname", "Phone", "Email", "Birthdate");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------");
        for (Contact contact : contacts) {
            System.out.printf("%-5d %-15s %-15s %-15s %-15s %-25s %-12s%n",
                    contact.getContactId(),
                    nullSafe(contact.getFirstName()),
                    nullSafe(contact.getLastName()),
                    nullSafe(contact.getNickname()),
                    nullSafe(contact.getPhonePrimary()),
                    nullSafe(contact.getEmail()),
                    contact.getBirthDate() != null ? contact.getBirthDate().toString() : "");
        }
    }

    private void printContact(Contact contact) {
        System.out.printf("ID: %d%n", contact.getContactId());
        System.out.printf("First Name: %s%n", nullSafe(contact.getFirstName()));
        System.out.printf("Middle Name: %s%n", nullSafe(contact.getMiddleName()));
        System.out.printf("Last Name: %s%n", nullSafe(contact.getLastName()));
        System.out.printf("Nickname: %s%n", nullSafe(contact.getNickname()));
        System.out.printf("Phone Primary: %s%n", nullSafe(contact.getPhonePrimary()));
        System.out.printf("Phone Secondary: %s%n", nullSafe(contact.getPhoneSecondary()));
        System.out.printf("Email: %s%n", nullSafe(contact.getEmail()));
        System.out.printf("LinkedIn URL: %s%n", nullSafe(contact.getLinkedinUrl()));
        System.out.printf("Birthdate: %s%n", contact.getBirthDate() != null ? contact.getBirthDate().toString() : "");
    }

    protected void pause() {
        uiManager.inputRead("Press Enter to continue...");
    }
}