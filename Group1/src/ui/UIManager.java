package ui;

import utils.ConsoleColors;
import java.util.Scanner;

public class UIManager {
    private Scanner scanner;

    public UIManager() {
        this.scanner = new Scanner(System.in);
    }

    public void clearScreen() {
        try {
            new ProcessBuilder("cls").inheritIO().start().waitFor();
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public void asciiArt(String art) {
        System.out.println(ConsoleColors.CYAN_BOLD + art + ConsoleColors.RESET);
    }

    public void displayStartupAnimation() {
        clearScreen();
        String animation = """
                ╔══════════════════════════════════════════════════════════╗
                ║                                                          ║
                ║      ROLE-BASED CONTACT MANAGEMENT SYSTEM               ║
                ║                                                          ║
                ║      ███████╗████████╗███████╗██╗   ██╗███████╗          ║
                ║      ██╔════╝╚══██╔══╝██╔════╝╚██╗ ██╔╝██╔════╝          ║
                ║      ███████╗   ██║   █████╗   ╚████╔╝ █████╗            ║
                ║      ╚════██║   ██║   ██╔══╝    ╚██╔╝  ██╔══╝            ║
                ║      ███████║   ██║   ███████╗   ██║   ███████╗          ║
                ║      ╚══════╝   ╚═╝   ╚══════╝   ╚═╝   ╚══════╝          ║
                ║                                                          ║
                ║  Initializing System...                                 ║
                ║                                                          ║
                ╚══════════════════════════════════════════════════════════╝
                """;
        asciiArt(animation);
        
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(300);
                System.out.print(ConsoleColors.YELLOW_BRIGHT + "." + ConsoleColors.RESET);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void displayShutdownAnimation() {
        clearScreen();
        String animation = """
                ╔══════════════════════════════════════════════════════════╗
                ║                                                          ║
                ║              THANK YOU FOR USING OUR SYSTEM             ║
                ║                                                          ║
                ║      ██████╗ ██╗   ██╗███████╗                          ║
                ║      ██╔══██╗╚██╗ ██╔╝██╔════╝                          ║
                ║      ██████╔╝ ╚████╔╝ █████╗                            ║
                ║      ██╔══██╗  ╚██╔╝  ██╔══╝                            ║
                ║      ██████╔╝   ██║   ███████╗                          ║
                ║      ╚═════╝    ╚═╝   ╚══════╝                          ║
                ║                                                          ║
                ║  System Shutting Down...                                ║
                ║                                                          ║
                ╚══════════════════════════════════════════════════════════╝
                """;
        asciiArt(animation);
        
        for (int i = 0; i < 4; i++) {
            try {
                Thread.sleep(400);
                System.out.print(ConsoleColors.RED_BRIGHT + "." + ConsoleColors.RESET);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void printSuccess(String message) {
        System.out.println(ConsoleColors.GREEN_BOLD + message + ConsoleColors.RESET);
    }

    public void printError(String message) {
        System.out.println(ConsoleColors.RED_BOLD + message + ConsoleColors.RESET);
    }

    public void printInfo(String message) {
        System.out.println(ConsoleColors.BLUE_BOLD + message + ConsoleColors.RESET);
    }

    public void printWarning(String message) {
        System.out.println(ConsoleColors.YELLOW_BOLD + message + ConsoleColors.RESET);
    }

    public void printHeader(String header) {
        System.out.println(ConsoleColors.CYAN_BOLD + "═══════════════════════════════════════════════════════════" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN_BOLD + header + ConsoleColors.RESET);
        System.out.println(ConsoleColors.CYAN_BOLD + "═══════════════════════════════════════════════════════════" + ConsoleColors.RESET);
    }

    public void printLine() {
        System.out.println(ConsoleColors.CYAN_BOLD + "───────────────────────────────────────────────────────────" + ConsoleColors.RESET);
    }

    public String inputRead(String prompt) {
        System.out.print(ConsoleColors.BLUE + prompt + ConsoleColors.RESET);
        return scanner.nextLine().trim();
    }

    public String passwordRead(String prompt) {
        System.out.print(ConsoleColors.BLUE + prompt + ConsoleColors.RESET);
        return scanner.nextLine().trim();
    }

    public int intInputRead(String prompt) {
        while (true) {
            try {
                String input = inputRead(prompt);
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printError("Invalid input. Please enter a valid integer.");
            }
        }
    }

    public void displayMenu(String fullName, String[] options) {
        clearScreen();
        printHeader("MENU - User: " + ConsoleColors.GREEN_BOLD + fullName + ConsoleColors.CYAN_BOLD);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        printLine();
    }

    public void pause() {
        inputRead("Press Enter to continue...");
    }

    public Scanner getScanner() {
        return scanner;
    }

    public void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
    public void BirdAnimation() {
    String[] frames = {
        ConsoleColors.CYAN +
        "        \\\\                   🕊️\n" +
        "         \\\\                 \n" +
        "          (> )              \n" +
        "         //                 \n" +
        "        //                  " +
        ConsoleColors.RESET,

        ConsoleColors.CYAN +
        "                     \\\\          🕊️\n" +
        "                      \\\\        \n" +
        "                       (> )     \n" +
        "                      //        \n" +
        "                     //         " +
        ConsoleColors.RESET,

        ConsoleColors.CYAN +
        "                              \\\\        🕊️\n" +
        "                               \\\\      \n" +
        "                                (> )   \n" +
        "                               //      \n" +
        "                              //       " +
        ConsoleColors.RESET
    };
    for (int i = 0; i < 6; i++) {
        clearScreen();
        System.out.println(frames[i % frames.length]);
        try { Thread.sleep(70); } catch (Exception ignored) {}
    }

    clearScreen(); 
}
}
