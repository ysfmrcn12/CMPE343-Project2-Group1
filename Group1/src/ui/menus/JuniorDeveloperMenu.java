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

public class JuniorDeveloperMenu {

    private final UIManager ui;
    private final ManagerLogin login;

    public JuniorDeveloperMenu(UIManager ui, ManagerLogin login) {
        this.ui = ui;
        this.login = login;
    }

    /**
     * true: users stays in the system,
     * false user logs out from Application.
     */
    public boolean display() {

        ui.BirdAnimation();  

        while (true) {

            ui.clearScreen();
            User currentUser = login.getCurrentUser();

            ui.printHeader("JUNIOR DEVELOPER MENU");
            if (currentUser != null) {
                ui.printSuccess("Welcome, " + currentUser.getName() + " " + currentUser.getSurname() + " (" + currentUser.getRole() + ")");
            }

            System.out.println();
            System.out.println("1 - List all contacts");
            System.out.println("2 - Search contacts");
            System.out.println("3 - Sort contacts");
            System.out.println("4 - Update existing contact");
            System.out.println("5 - Change password");
            System.out.println("6 - Logout");

            String choiceStr = ui.inputRead("Select an option: ");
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
                    ui.printSuccess("Logging out...");
                    pause();
                    return false;
                default:
                    ui.printError("Invalid selection. Please try again.");
                    pause();
            }
        }
    }

    // ========== LIST ALL CONTACTS ==========

    private void listAllContacts() {
        ui.clearScreen();
        ui.printHeader("ALL CONTACTS");

        // şu an getContacts(userId) userId'i kullanmıyor, tüm contact'ları çekiyor
        List<Contact> contacts = ManageDatabase.getContacts(0);

        if (contacts.isEmpty()) {
            ui.printError("No contacts found.");
        } else {
            printContacts(contacts);
        }

        pause();
    }

    // ========== SEARCH MENU (10 ARAMA) ==========

    private void searchMenu() {
        while (true) {
            ui.clearScreen();
            ui.printHeader("SEARCH CONTACTS");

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

            String choiceStr = ui.inputRead("Select a search option: ");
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
                    ui.printError("Invalid selection. Please try again.");
                    pause();
            }
        }
    }

    // ---- Single-field searchler ----

    private void searchByFirstName() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY FIRST NAME");
        String value = ui.inputRead("Enter first name (or part of it): ");
        List<Contact> contacts = ManageDatabase.searchByFirstName(value);
        showSearchResult(contacts);
    }

    private void searchByLastName() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY LAST NAME");
        String value = ui.inputRead("Enter last name (or part of it): ");
        List<Contact> contacts = ManageDatabase.searchByLastName(value);
        showSearchResult(contacts);
    }

    private void searchByNickname() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY NICKNAME");
        String value = ui.inputRead("Enter nickname (or part of it): ");
        List<Contact> contacts = ManageDatabase.searchByNickname(value);
        showSearchResult(contacts);
    }

    private void searchByEmail() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY EMAIL");
        String value = ui.inputRead("Enter email or substring (e.g. 'gmail'): ");
        List<Contact> contacts = ManageDatabase.searchByEmail(value);
        showSearchResult(contacts);
    }

    private void searchByPhone() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY PHONE");
        String value = ui.inputRead("Enter phone or substring: ");
        List<Contact> contacts = ManageDatabase.searchByPhone(value);
        showSearchResult(contacts);
    }

    // ---- Multi-field searchler ----

    private void searchFirstNameBirthMonth() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY FIRST NAME + BIRTH MONTH");

        String name = ui.inputRead("Enter first name (or part): ");
        String monthStr = ui.inputRead("Enter birth month (1-12): ");
        int month = parseIntSafe(monthStr, -1);
        if (month < 1 || month > 12) {
            ui.printError("Invalid month. Must be between 1 and 12.");
            pause();
            return;
        }

        List<Contact> contacts = ManageDatabase.searchByFirstNameAndBirthMonth(name, month);
        showSearchResult(contacts);
    }

    private void searchPhoneEmail() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY PHONE SUBSTRING + EMAIL SUBSTRING");

        String phoneSub = ui.inputRead("Enter phone substring (e.g. '55'): ");
        String emailSub = ui.inputRead("Enter email substring (e.g. 'yah'): ");

        List<Contact> contacts = ManageDatabase.searchByPhoneAndEmail(phoneSub, emailSub);
        showSearchResult(contacts);
    }

    private void searchLastNameLinkedIn() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY LAST NAME + HAS LINKEDIN URL");

        String lastName = ui.inputRead("Enter last name (or part): ");
        List<Contact> contacts = ManageDatabase.searchByLastNameWithLinkedIn(lastName);
        showSearchResult(contacts);
    }

    private void searchFirstLastName() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY FIRST NAME + LAST NAME");

        String first = ui.inputRead("Enter first name (or part): ");
        String last = ui.inputRead("Enter last name (or part): ");

        List<Contact> contacts = ManageDatabase.searchByFirstAndLastName(first, last);
        showSearchResult(contacts);
    }

    private void searchBirthYearEmailDomain() {
        ui.clearScreen();
        ui.printHeader("SEARCH BY BIRTH YEAR + EMAIL DOMAIN");

        String yearStr = ui.inputRead("Enter birth year (e.g. 1999): ");
        int year = parseIntSafe(yearStr, -1);
        if (year < 1900 || year > 2100) {
            ui.printError("Invalid year.");
            pause();
            return;
        }

        String domain = ui.inputRead("Enter email domain substring (e.g. '@gmail.com' or 'gmail'): ");

        List<Contact> contacts = ManageDatabase.searchByBirthYearAndEmailDomain(year, domain);
        showSearchResult(contacts);
    }

    private void showSearchResult(List<Contact> contacts) {
        if (contacts.isEmpty()) {
            ui.printError("No contacts found matching criteria.");
        } else {
            printContacts(contacts);
        }
        pause();
    }

    // ========== SORT MENU ==========

    private void sortMenu() {
        ui.clearScreen();
        ui.printHeader("SORT CONTACTS");

        System.out.println("Sort by which field?");
        System.out.println("1 - First Name");
        System.out.println("2 - Last Name");
        System.out.println("3 - Birth Date");
        System.out.println("4 - Phone (primary)");
        System.out.println("5 - Email");

        String fieldChoiceStr = ui.inputRead("Select field: ");
        int fieldChoice = parseIntSafe(fieldChoiceStr, -1);

        String field;
        switch (fieldChoice) {
            case 1: field = "first_name"; break;
            case 2: field = "last_name"; break;
            case 3: field = "birth_date"; break;
            case 4: field = "phone_primary"; break;
            case 5: field = "email"; break;
            default:
                ui.printError("Invalid field selection.");
                pause();
                return;
        }

        String order = ui.inputRead("Order (A for ascending, D for descending): ");
        boolean ascending = !order.equalsIgnoreCase("D");

        List<Contact> contacts = ManageDatabase.sortContacts(field, ascending);
        if (contacts.isEmpty()) {
            ui.printError("No contacts found.");
        } else {
            printContacts(contacts);
        }
        pause();
    }

    // ========== UPDATE CONTACT FLOW ==========

    private void updateContactFlow() {
        ui.clearScreen();
        ui.printHeader("UPDATE EXISTING CONTACT");

        String idStr = ui.inputRead("Enter contact ID to update: ");
        int contactId = parseIntSafe(idStr, -1);
        if (contactId <= 0) {
            ui.printError("Invalid contact ID.");
            pause();
            return;
        }

        Contact existing = ManageDatabase.getContactById(contactId);
        if (existing == null) {
            ui.printError("No contact found with ID: " + contactId);
            pause();
            return;
        }

        ui.printSuccess("Current contact information:");
        printSingleContact(existing);
        System.out.println();
        ui.printSuccess("Press ENTER to keep existing value.");

        String newFirstName = ui.inputRead("First Name [" + nullSafe(existing.getFirstName()) + "]: ");
        String newMiddleName = ui.inputRead("Middle Name [" + nullSafe(existing.getMiddleName()) + "]: ");
        String newLastName = ui.inputRead("Last Name [" + nullSafe(existing.getLastName()) + "]: ");
        String newNickname = ui.inputRead("Nickname [" + nullSafe(existing.getNickname()) + "]: ");
        String newPhonePrimary = ui.inputRead("Primary Phone [" + nullSafe(existing.getPhonePrimary()) + "]: ");
        String newPhoneSecondary = ui.inputRead("Secondary Phone [" + nullSafe(existing.getPhoneSecondary()) + "]: ");
        String newEmail = ui.inputRead("Email [" + nullSafe(existing.getEmail()) + "]: ");
        String newLinkedin = ui.inputRead("LinkedIn URL [" + nullSafe(existing.getLinkedinUrl()) + "]: ");
        String newBirthDateStr = ui.inputRead("Birth Date [" + (existing.getBirthDate() != null ? existing.getBirthDate().toString() : "yyyy-MM-dd or empty") + "]: ");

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
                ui.printError("Invalid date format. Keeping existing birth date.");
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
            ui.printSuccess("Contact updated successfully.");
        } else {
            ui.printError("Failed to update contact.");
        }
        pause();
    }

    // ========== CHANGE PASSWORD FLOW ==========

    private void changePasswordFlow() {
        ui.clearScreen();
        ui.printHeader("CHANGE PASSWORD");

        User currentUser = login.getCurrentUser();
        if (currentUser == null) {
            ui.printError("No user logged in.");
            pause();
            return;
        }

        String currentPassword = ui.passwordRead("Enter current password: ");
        String currentHash = PasswordHasher.hashPassword(currentPassword);

        if (!currentHash.equals(currentUser.getPasswordHash())) {
            ui.printError("Current password is incorrect.");
            pause();
            return;
        }

        String newPassword = ui.passwordRead("Enter new password: ");
        String confirmPassword = ui.passwordRead("Confirm new password: ");

        if (!newPassword.equals(confirmPassword)) {
            ui.printError("Passwords do not match.");
            pause();
            return;
        }

        String newHash = PasswordHasher.hashPassword(newPassword);
        boolean success = ManageDatabase.passwordChange(currentUser.getUserId(), newHash);

        if (success) {
            ui.printSuccess("Password changed successfully.");
        } else {
            ui.printError("Failed to change password.");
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

    private void pause() {
        ui.inputRead("Press ENTER to continue...");
    }
}

