//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;
import java.util.Scanner;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final User user = new User("Sadiq Ibrahim", "daski@gmail.com", "09060377063");

    public static void main(String[] args) {
        startApp();
    }

    private static void startApp() {
        int choice;
        do {
            displayMenu();

            choice = input.nextInt();
            input.nextLine();



            switch (choice) {
                case 1 -> createPhoneBook();
                case 2 -> addContact();
                case 3 -> deleteContact();
                case 4 -> updateContact();
                case 5 -> listAllContact();
                case 0 -> System.out.println("Exiting PhoneBook...Goodbye!");
                default -> System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);
    }

    private static void displayMenu() {
        System.out.println("==== WELCOME TO PHONEBOOK ====");
        System.out.println("1. Create a Phone Book");
        System.out.println("2. Add Contact");
        System.out.println("3. Delete Contact");
        System.out.println("4. Update Contact");
        System.out.println("5. List All Contact");
        System.out.println("0. Exit");
        System.out.print("Select an option: ");
    }

    private static void createPhoneBook() {
        System.out.print("Enter Phone Book Name: ");
        String name = input.nextLine();
        System.out.print("Enter Phone Book Password: ");
        String password = input.nextLine();
        user.createPhoneBook(name, password);
    }

    private static void addContact() {
        System.out.print("Enter Phone Book Name: ");
        String name = input.nextLine();
        System.out.print("Enter first name: ");
        String firstName = input.nextLine();
        System.out.print("Enter last name: ");
        String lastName = input.nextLine();
        System.out.print("Enter email: ");
        String email = input.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = input.nextLine();
        user.addContactToPhoneBook(name, firstName, lastName, email, phoneNumber);
    }

    private static void deleteContact() {
        System.out.print("Enter Phone Book Name: ");
        String name = input.nextLine();
        System.out.println("Enter first name: ");
        String firstName = input.nextLine();
        System.out.println("Enter last name: ");
        String lastName = input.nextLine();
        user.deleteContactFromPhoneBook(name, firstName, lastName);
    }

    private static void updateContact() {
        System.out.print("Enter Phone Book Name: ");
        String name = input.nextLine();
        System.out.print("Enter old first name: ");
        String oldFirstName = input.nextLine();
        System.out.print("Enter old last name: ");
        String oldLastName = input.nextLine();
        System.out.print("Enter new first name: ");
        String newFirstName = input.nextLine();
        System.out.print("Enter new last name: ");
        String newLastName = input.nextLine();
        System.out.print("Enter email: ");
        String email = input.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = input.nextLine();
        user.updateContactInPhoneBook(name, oldFirstName, oldLastName, email, newFirstName, newLastName, phoneNumber);
    }

    private static void listAllContact() {
        System.out.print("Enter Phone Book Name: ");
        String name = input.nextLine();
        user.listAllContactsInPhoneBook(name);
    }
    public static String input(String message){
        System.out.print(message);
        return input.nextLine();
    }
    public static String print(String  message){
        return JOptionPane.showInputDialog(message);
    }

}