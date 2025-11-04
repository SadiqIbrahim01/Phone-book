import java.util.ArrayList;
import java.util.List;

public class User {
    private String name;
    private String email;
    private String phoneNumber;
    private List<PhoneBook> phoneBooks;

    public User(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.phoneBooks = new ArrayList<>();
    }

    public void createPhoneBook(String phoneBookName, String password) {
        phoneBooks.add(new PhoneBook(phoneBookName,  password));
        System.out.println("PhoneBook " + phoneBookName + " created successfully");
    }

    public List<PhoneBook> getPhoneBooks() {
        return phoneBooks;
    }

    private PhoneBook findPhoneBook(String phoneBookName) {
        for (PhoneBook phoneBook : phoneBooks) {
            if (phoneBook.getPhoneBookName().equals(phoneBookName)) {
                return phoneBook;
            }
        }
        System.out.println("PhoneBook " + phoneBookName + " does not exist");
        return null;
    }

    public void addContactToPhoneBook(String phoneBookName, String firstName, String lastName, String email, String phoneNumber) {
        PhoneBook phoneBook = findPhoneBook(phoneBookName);
        if (phoneBook == null) return;
        phoneBook.addContact(new Contact(firstName, lastName, email, phoneNumber));
        System.out.println("contact added successfully to " + phoneBookName);
    }

    public void deleteContactFromPhoneBook(String phoneBookName, String firstName, String lastName) {
        PhoneBook phoneBook = findPhoneBook(phoneBookName);
        if (phoneBook == null) return;
        phoneBook.deleteContact(firstName, lastName);
        System.out.println("Contact deleted successfully from " + phoneBookName);
    }

    public void updateContactInPhoneBook(String phoneBookName, String oldFirstName, String oldLastName,
                                         String newFirstName, String newLastName, String newEmail, String newPhoneNumber) {
        PhoneBook phoneBook = findPhoneBook(phoneBookName);
        if (phoneBook == null) return;
        phoneBook.updateContact(oldFirstName, oldLastName, newFirstName, newLastName, newEmail, newPhoneNumber);
        System.out.println("Contact updated successfully from " + phoneBookName);
    }

    public void listAllContactsInPhoneBook(String phoneBookName) {
        PhoneBook phoneBook = findPhoneBook(phoneBookName);
        if (phoneBook == null) return;
        phoneBook.listAllContacts();
        System.out.println("Contact listed successfully from " + phoneBookName);
    }

    public void lockPhoneBook(String phoneBookName) {
        PhoneBook phoneBook = findPhoneBook(phoneBookName);
        if (phoneBook == null) return;
        phoneBook.lockPhoneBook();
    }

    public void unlockPhoneBook(String phoneBookName, String password) {
        PhoneBook phoneBook = findPhoneBook(phoneBookName);
        if (phoneBook == null) return;
        phoneBook.unlockPhoneBook(password);
    }

}
