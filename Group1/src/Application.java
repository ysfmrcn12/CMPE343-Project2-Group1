import authentication.ManagerLogin;
import authentication.PasswordHasher;
import database.ConnectDatabase;
import database.InitializeDatabase;
import database.ManageDatabase;
import models.User;
import ui.UIManager;
import ui.menus.TesterMenu;
import ui.menus.JuniorDeveloperMenu;
import ui.menus.SeniorDeveloperMenu;
import ui.menus.ManagerMenu;

public class Application {
    private UIManager uiManager;
    private ManagerLogin loginManager;

    public Application() {
        this.uiManager = new UIManager();
        this.loginManager = new ManagerLogin();
    }

    public void start() {
        uiManager.displayStartupAnimation();

        InitializeDatabase.initialize();
        initializeDefaultUsers();

        while (true) {

            if(!loginManager.isLoggedIn()) {
                displayLoginScreen();
            }


            if(loginManager.isLoggedIn()) {
                handleUserMenu();
            }
        }
    }

    private void displayLoginScreen() {
        uiManager.clearScreen();
        uiManager.printHeader("LOGIN SCREEN");

        while(true) {
            String username = uiManager.inputRead("Enter Username: ");
            String password = uiManager.passwordRead("Enter Password: ");

            if(username.equalsIgnoreCase("exit")){
                uiManager.printInfo("Exiting application");
                shutdown();
                return;
            }

            if(loginManager.login(username, password)) {
                User user = loginManager.getCurrentUser();
                uiManager.printSuccess("Login successful! Welcome, " + user.getName() + ".");
                try {
                    Thread.sleep(1500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                break;
            } else {
                uiManager.printError("Invalid credentials. Please try again.");
            }
        }
    }

    private void handleUserMenu() {
        User currentUser = loginManager.getCurrentUser();
        boolean stayLoggedIn = true;
        switch(currentUser.getRole()) {
            case "Tester":
                TesterMenu testerMenu = new TesterMenu(uiManager, loginManager);

                stayLoggedIn = testerMenu.displayMenu();
                break;
            case "Junior Developer":
                JuniorDeveloperMenu juniorMenu = new JuniorDeveloperMenu(uiManager, loginManager);
                stayLoggedIn = juniorMenu.display();
                break;
            case "Senior Developer":
                SeniorDeveloperMenu seniorMenu = new SeniorDeveloperMenu(uiManager, loginManager);
                stayLoggedIn = seniorMenu.display();
                break;
            case "Manager":
                ManagerMenu managerMenu = new ManagerMenu(uiManager, loginManager);
                stayLoggedIn = managerMenu.display();
                break;
            default:
                uiManager.printError("Unknown role. Logging out.");
                loginManager.logout();
                stayLoggedIn = false;
        }

        if(!stayLoggedIn) {
            loginManager.logout();
        }
    }

    private void initializeDefaultUsers() {
        String[][] defaultUsers = {

                {"tt", "tt", "Tunahan", "Özcan"},
                {"jd", "jd", "Junior", "Developer"},
                {"sd", "sd", "Senior", "Developer"},
                {"man", "man", "Manager", "User"},
        };

        for (String[] userData : defaultUsers) {
            if (ManageDatabase.getUser(userData[0]) == null) {

                String hashedPassword = userData[1];
                try {
                    hashedPassword = PasswordHasher.hashPassword(userData[1]);
                } catch (Exception e) {
                    System.err.println("Password hash error: " + e.getMessage());
                }

                User user = new User(userData[0], hashedPassword, userData[2], userData[3],
                        userData[0].equals("tt") ? "Tester" :
                                userData[0].equals("jd") ? "Junior Developer" :
                                        userData[0].equals("sd") ? "Senior Developer" :
                                                "Manager"
                );
                ManageDatabase.userAdd(user);
            }
        }
    }

    public void shutdown() {
        uiManager.displayShutdownAnimation();
        ConnectDatabase.connectionClose();
        if(uiManager != null) {
            uiManager.closeScanner();
        }
        System.exit(0);
    }

    public static void main(String[] args) {
        Application app = new Application();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            app.shutdown();
        }));
        try {
            app.start();
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
            e.printStackTrace();
            app.shutdown();
        }
    }
}