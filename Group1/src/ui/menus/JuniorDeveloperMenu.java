package ui.menus;

import authentication.ManagerLogin;
import authentication.PasswordHasher;
import database.ManageDatabase;
import models.Contact;
import models.User;
import ui.UIManager;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class JuniorDeveloperMenu extends BaseMenu  {

    public JuniorDeveloperMenu(UIManager ui, ManagerLogin login) {
        super(ui, login);
    }

    @Override
    public boolean displayMenu() {
        return display();
    }

    /**
     * true: users stays in the system,
     * false user logs out from Application.
     */
    public boolean display() {

        uiManager.BirdAnimation();  

        while (true) {

            uiManager.clearScreen();
            User currentUser = managerLogin.getCurrentUser();

            uiManager.printHeader("JUNIOR DEVELOPER MENU");
            if (currentUser != null) {
                uiManager.printSuccess("Welcome, " + currentUser.getName() + " " + currentUser.getSurname() + " (" + currentUser.getRole() + ")");
            }

            System.out.println();
            System.out.println("1 - List all contacts");
            System.out.println("2 - Search contacts");
            System.out.println("3 - Sort contacts");
            System.out.println("4 - Update existing contact");
            System.out.println("5 - Change password");
            System.out.println("6 - Logout");

            String choiceStr = uiManager.inputRead("Select an option: ");
            int choice = parseIntSafe(choiceStr, -1);

            switch (choice) {
                case 1:
                    listAllContacts();
                    break;
                case 2:
                    searchMenu();
                    break;
                case 3:
                    sortMenu();
                    break;
                case 4:
                    updateContactFlow();
                    break;
                case 5:
                    changePasswordFlow();
                    break;
                case 6:
                    uiManager.printSuccess("Logging out...");
                    pause();
                    return false;
                default:
                    uiManager.printError("Invalid selection. Please try again.");
                    pause();
            }
        }
    }

    // ========== LIST ALL CONTACTS ==========

    private void listAllContacts() {
        uiManager.clearScreen();
        uiManager.printHeader("ALL CONTACTS");

        // şu an getContacts(userId) userId'i kullanmıyor, tüm contact'ları çekiyor
        List<Contact> contacts = ManageDatabase.getContacts(0);

        if (contacts.isEmpty()) {
            uiManager.printError("No contacts found.");
        } else {
            printContacts(contacts);
        }

        pause();
    }

    // ========== SEARCH MENU (10 ARAMA) ==========

    private void searchMenu() {
        while (true) {
            uiManager.clearScreen();
            uiManager.printHeader("SEARCH CONTACTS");

            System.out.println("1 - Search by First Name");
            System.out.println("2 - Search by Last Name");
            System.out.println("3 - Search by Nickname");
            System.out.println("4 - Search by Email");
            System.out.println("5 - Search by Phone");
            System.out.println("----------------------------------");
            System.out.println("6  - First Name + Birth Month");
            System.out.println("7  - Phone substring + Email substring");
            System.out.println("8  - Last Name + Has LinkedIn URL");
            System.out.println("9  - First Name + Last Name");
            System.out.println("10 - Birth Year + Email Domain");
            System.out.println("----------------------------------");
            System.out.println("11 - Back to main menu");

            String choiceStr = uiManager.inputRead("Select a search option: ");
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
                    searchFirstNameBirthMonth();
                    break;
                case 7:
                    searchPhoneEmail();
                    break;
                case 8:
                    searchLastNameLinkedIn();
                    break;
                case 9:
                    searchFirstLastName();
                    break;
                case 10:
                    searchBirthYearEmailDomain();
                    break;
                case 11:
                    return;
                default:
                    uiManager.printError("Invalid selection. Please try again.");
                    pause();
            }
        }
    }

    // ---- Single-field searchler ----

    private void searchByFirstName() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY FIRST NAME");
        String value = uiManager.inputRead("Enter first name (or part of it): ");
        List<Contact> contacts = ManageDatabase.searchByFirstName(value);
        showSearchResult(contacts);
    }

    private void searchByLastName() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY LAST NAME");
        String value = uiManager.inputRead("Enter last name (or part of it): ");
        List<Contact> contacts = ManageDatabase.searchByLastName(value);
        showSearchResult(contacts);
    }

    private void searchByNickname() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY NICKNAME");
        String value = uiManager.inputRead("Enter nickname (or part of it): ");
        List<Contact> contacts = ManageDatabase.searchByNickname(value);
        showSearchResult(contacts);
    }

    private void searchByEmail() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY EMAIL");
        String value = uiManager.inputRead("Enter email or substring (e.g. 'gmail'): ");
        List<Contact> contacts = ManageDatabase.searchByEmail(value);
        showSearchResult(contacts);
    }

    private void searchByPhone() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY PHONE");
        String value = uiManager.inputRead("Enter phone or substring: ");
        List<Contact> contacts = ManageDatabase.searchByPhone(value);
        showSearchResult(contacts);
    }

    // ---- Multi-field searchler ----

    private void searchFirstNameBirthMonth() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY FIRST NAME + BIRTH MONTH");

        String name = uiManager.inputRead("Enter first name (or part): ");
        String monthStr = uiManager.inputRead("Enter birth month (1-12): ");
        int month = parseIntSafe(monthStr, -1);
        if (month < 1 || month > 12) {
            uiManager.printError("Invalid month. Must be between 1 and 12.");
            pause();
            return;
        }

        List<Contact> contacts = ManageDatabase.searchByFirstNameAndBirthMonth(name, month);
        showSearchResult(contacts);
    }

    private void searchPhoneEmail() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY PHONE SUBSTRING + EMAIL SUBSTRING");

        String phoneSub = uiManager.inputRead("Enter phone substring (e.g. '55'): ");
        String emailSub = uiManager.inputRead("Enter email substring (e.g. 'yah'): ");

        List<Contact> contacts = ManageDatabase.searchByPhoneAndEmail(phoneSub, emailSub);
        showSearchResult(contacts);
    }

    private void searchLastNameLinkedIn() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY LAST NAME + HAS LINKEDIN URL");

        String lastName = uiManager.inputRead("Enter last name (or part): ");
        List<Contact> contacts = ManageDatabase.searchByLastNameWithLinkedIn(lastName);
        showSearchResult(contacts);
    }

    private void searchFirstLastName() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY FIRST NAME + LAST NAME");

        String first = uiManager.inputRead("Enter first name (or part): ");
        String last = uiManager.inputRead("Enter last name (or part): ");

        List<Contact> contacts = ManageDatabase.searchByFirstAndLastName(first, last);
        showSearchResult(contacts);
    }

    private void searchBirthYearEmailDomain() {
        uiManager.clearScreen();
        uiManager.printHeader("SEARCH BY BIRTH YEAR + EMAIL DOMAIN");

        String yearStr = uiManager.inputRead("Enter birth year (e.g. 1999): ");
        int year = parseIntSafe(yearStr, -1);
        if (year < 1900 || year > 2100) {
            uiManager.printError("Invalid year.");
            pause();
            return;
        }

        String domain = uiManager.inputRead("Enter email domain substring (e.g. '@gmail.com' or 'gmail'): ");

        List<Contact> contacts = ManageDatabase.searchByBirthYearAndEmailDomain(year, domain);
        showSearchResult(contacts);
    }

    private void showSearchResult(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            uiManager.printError("No contacts found matching criteria.");
        } else {
            printContacts(contacts);
        }
        pause();
    }

    // ========== SORT MENU ==========

    private void sortMenu() {
        uiManager.clearScreen();
        uiManager.printHeader("SORT CONTACTS");

        System.out.println("Sort by which field?");
        System.out.println("1 - First Name");
        System.out.println("2 - Last Name");
        System.out.println("3 - Birth Date");
        System.out.println("4 - Phone (primary)");
        System.out.println("5 - Email");

        String fieldChoiceStr = uiManager.inputRead("Select field: ");
        int fieldChoice = parseIntSafe(fieldChoiceStr, -1);

        String field;
        switch (fieldChoice) {
            case 1: field = "first_name"; break;
            case 2: field = "last_name"; break;
            case 3: field = "birth_date"; break;
            case 4: field = "phone_primary"; break;
            case 5: field = "email"; break;
            default:
                uiManager.printError("Invalid field selection.");
                pause();
                return;
        }

        String order = uiManager.inputRead("Order (A for ascending, D for descending): ");
        boolean ascending = !order.equalsIgnoreCase("D");

        List<Contact> contacts = ManageDatabase.sortContacts(field, ascending);
        if (contacts.isEmpty()) {
            uiManager.printError("No contacts found.");
        } else {
            printContacts(contacts);
        }
        pause();
    }

    // ========== UPDATE CONTACT FLOW ==========

    private void updateContactFlow() {
        uiManager.clearScreen();
        uiManager.printHeader("UPDATE EXISTING CONTACT");

        String idStr = uiManager.inputRead("Enter contact ID to update: ");
        int contactId = parseIntSafe(idStr, -1);
        if (contactId <= 0) {
            uiManager.printError("Invalid contact ID.");
            pause();
            return;
        }

        Contact existing = ManageDatabase.getContactById(contactId);
        if (existing == null) {
            uiManager.printError("No contact found with ID: " + contactId);
            pause();
            return;
        }

        uiManager.printSuccess("Current contact information:");
        printSingleContact(existing);
        System.out.println();
        uiManager.printSuccess("Press ENTER to keep existing value.");

        String newFirstName = uiManager.inputRead("First Name [" + nullSafe(existing.getFirstName()) + "]: ");
        String newMiddleName = uiManager.inputRead("Middle Name [" + nullSafe(existing.getMiddleName()) + "]: ");
        String newLastName = uiManager.inputRead("Last Name [" + nullSafe(existing.getLastName()) + "]: ");
        String newNickname = uiManager.inputRead("Nickname [" + nullSafe(existing.getNickname()) + "]: ");
        String newPhonePrimary = uiManager.inputRead("Primary Phone [" + nullSafe(existing.getPhonePrimary()) + "]: ");
        String newPhoneSecondary = uiManager.inputRead("Secondary Phone [" + nullSafe(existing.getPhoneSecondary()) + "]: ");
        String newEmail = uiManager.inputRead("Email [" + nullSafe(existing.getEmail()) + "]: ");
        String newLinkedin = uiManager.inputRead("LinkedIn URL [" + nullSafe(existing.getLinkedinUrl()) + "]: ");
        String newBirthDateStr = uiManager.inputRead("Birth Date [" + (existing.getBirthDate() != null ? existing.getBirthDate().toString() : "yyyy-MM-dd or empty") + "]: ");

        String firstName = newFirstName.isEmpty() ? existing.getFirstName() : newFirstName;
        String middleName = newMiddleName.isEmpty() ? existing.getMiddleName() : newMiddleName;
        String lastName = newLastName.isEmpty() ? existing.getLastName() : newLastName;
        String nickname = newNickname.isEmpty() ? existing.getNickname() : newNickname;
        String phonePrimary = newPhonePrimary.isEmpty() ? existing.getPhonePrimary() : newPhonePrimary;
        String phoneSecondary = newPhoneSecondary.isEmpty() ? existing.getPhoneSecondary() : newPhoneSecondary;
        String email = newEmail.isEmpty() ? existing.getEmail() : newEmail;
        String linkedin = newLinkedin.isEmpty() ? existing.getLinkedinUrl() : newLinkedin;

        LocalDate birthDate = existing.getBirthDate();
        if (!newBirthDateStr.isEmpty()) {
            try {
                birthDate = LocalDate.parse(newBirthDateStr); // format: yyyy-MM-dd
            } catch (DateTimeParseException e) {
                uiManager.printError("Invalid date format. Keeping existing birth date.");
            }
        }

        boolean success = ManageDatabase.updateContactBasicInfo(
                contactId,
                firstName,
                middleName,
                lastName,
                nickname,
                phonePrimary,
                phoneSecondary,
                email,
                linkedin,
                birthDate
        );

        if (success) {
            uiManager.printSuccess("Contact updated successfully.");
        } else {
            uiManager.printError("Failed to update contact.");
        }
        pause();
    }

    // ========== CHANGE PASSWORD FLOW ==========

    private void changePasswordFlow() {
        uiManager.clearScreen();
        uiManager.printHeader("CHANGE PASSWORD");

        User currentUser = managerLogin.getCurrentUser();
        if (currentUser == null) {
            uiManager.printError("No user logged in.");
            pause();
            return;
        }

        String currentPassword = uiManager.passwordRead("Enter current password: ");
        String currentHash = PasswordHasher.hashPassword(currentPassword);

        if (!currentHash.equals(currentUser.getPasswordHash())) {
            uiManager.printError("Current password is incorrect.");
            pause();
            return;
        }

        String newPassword = uiManager.passwordRead("Enter new password: ");
        String confirmPassword = uiManager.passwordRead("Confirm new password: ");

        if (!newPassword.equals(confirmPassword)) {
            uiManager.printError("Passwords do not match.");
            pause();
            return;
        }

        String newHash = PasswordHasher.hashPassword(newPassword);
        boolean success = ManageDatabase.passwordChange(currentUser.getUserId(), newHash);

        if (success) {
            uiManager.printSuccess("Password changed successfully.");
        } else {
            uiManager.printError("Failed to change password.");
        }
        pause();
    }

    // ========== HELPER METHODS ==========

    private int parseIntSafe(String input, int defaultValue) {
        try {
            return Integer.parseInt(input.trim());
        } catch (Exception e) {
            return defaultValue;
        }
    }

    private String nullSafe(String value) {
        return value == null ? "" : value;
    }

    private void printContacts(List<Contact> contacts) {
        System.out.println();
        System.out.printf("%-5s %-15s %-15s %-15s %-15s %-25s %-12s%n",
                "ID", "First Name", "Last Name", "Nickname", "Phone", "Email", "Birth Date");
        System.out.println("---------------------------------------------------------------------------------------------");
        for (Contact c : contacts) {
            System.out.printf("%-5d %-15s %-15s %-15s %-15s %-25s %-12s%n",
                    c.getContactId(),
                    nullSafe(c.getFirstName()),
                    nullSafe(c.getLastName()),
                    nullSafe(c.getNickname()),
                    nullSafe(c.getPhonePrimary()),
                    nullSafe(c.getEmail()),
                    c.getBirthDate() != null ? c.getBirthDate().toString() : "");
        }
    }

    private void printSingleContact(Contact c) {
        System.out.println("-------------------------------------");
        System.out.println("ID          : " + c.getContactId());
        System.out.println("First Name  : " + nullSafe(c.getFirstName()));
        System.out.println("Middle Name : " + nullSafe(c.getMiddleName()));
        System.out.println("Last Name   : " + nullSafe(c.getLastName()));
        System.out.println("Nickname    : " + nullSafe(c.getNickname()));
        System.out.println("Phone (prim): " + nullSafe(c.getPhonePrimary()));
        System.out.println("Phone (sec) : " + nullSafe(c.getPhoneSecondary()));
        System.out.println("Email       : " + nullSafe(c.getEmail()));
        System.out.println("LinkedIn    : " + nullSafe(c.getLinkedinUrl()));
        System.out.println("Birth Date  : " + (c.getBirthDate() != null ? c.getBirthDate().toString() : ""));
        System.out.println("-------------------------------------");
    }

    @Override
    protected void pause() {
        uiManager.inputRead("Press ENTER to continue...");
    }
}