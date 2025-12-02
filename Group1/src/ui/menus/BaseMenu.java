package ui.menus;

import authentication.ManagerLogin;
import ui.UIManager;
import models.Contact;
import models.User;
import utils.ConsoleColors;
import java.util.List;

public abstract class BaseMenu implements Menu {
    protected UIManager uiManager;
    protected ManagerLogin managerLogin;

    protected BaseMenu(UIManager uiManager, ManagerLogin managerLogin) {
        this.uiManager = uiManager;
        this.managerLogin = managerLogin;
    }

    protected void pause() {
        uiManager.pause();
    }

    protected String truncate(String text, int maxLength) {
        if(text == null) {
            return "";
        }
        return text.length() > maxLength ? text.substring(0, maxLength - 3) + "..." : text;
    }

    protected void displayContacts(List<Contact> contacts) {
        System.out.println();
        System.out.printf(ConsoleColors.CYAN_BOLD + "%-5s %-15s %-15s %-20s %-30s%n" + ConsoleColors.RESET,
                "ID", "First Name", "Last Name", "Phone", "Email");
        uiManager.printLine();
        for (Contact contact : contacts) {
            System.out.printf("%-5d %-15s %-15s %-20s %-30s%n",
                    contact.getContactId(),
                    truncate(contact.getFirstName(), 15),
                    truncate(contact.getLastName(), 15),
                    truncate(contact.getPhonePrimary(), 20),
                    truncate(contact.getEmail(), 30));
        }
    }

    protected void displayContactDetails(Contact contact) {
        uiManager.printLine();
        System.out.println("ID:" + contact.getContactId());
        System.out.println("First Name" + contact.getFirstName());
        System.out.println("Last Name" + contact.getLastName());
        System.out.println("Phone (Primary)" + contact.getPhonePrimary());
        System.out.println("Email" + contact.getEmail());
        uiManager.printLine();
    }

    protected void displayUsers(List<User> users) {
        System.out.println();
        System.out.printf(ConsoleColors.CYAN_BOLD + "%-5s %-15s %-15s %-20s %-20s%n" + ConsoleColors.RESET,
                "ID", "Username", "Name", "Surname", "Role");
        uiManager.printLine();
        for (User user : users) {
            System.out.printf("%-5d %-15s %-15s %-20s%n",
                    user.getUserId(),
                    truncate(user.getUsername(), 15),
                    truncate(user.getName(), 15),
                    truncate(user.getSurname(), 20),
                    truncate(user.getRole(), 20));
        }
    }

    protected void displayUserDetails(User user) {
        uiManager.printLine();
        System.out.println("ID:" + user.getUserId());
        System.out.println("Username" + user.getUsername());
        System.out.println("Name" + user.getName());
        System.out.println("Surname" + user.getSurname());
        System.out.println("Role" + user.getRole());
        uiManager.printLine();
    }
}   
