import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PhoneBook {
    private static int counter = 1;
    private int id;
    private String phoneBookName;
    private ArrayList<Contact> contacts;
    private String password;
    public boolean isLocked;

    public PhoneBook(String phoneBookName, String password) {
        this.phoneBookName = phoneBookName;
        this.id = counter++;
        contacts = new ArrayList<>();
        this.password = password;
        this.isLocked = false;
        contacts.add(new Contact("Leo", "Messi", "messi@gmail.com", "2346546789"));
        contacts.add(new Contact("Lamine", "Yamal", "yamal@gmail.com", "2654324678"));
        contacts.add(new Contact("Pedri", "Gonzalez", "pedri@gmail.com", "0976554678"));
    }

    public void addContact(Contact contact) {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to add contact.");
            return;
        }
        contacts.add(contact);
    }

    public boolean deleteContact(String firstName, String lastName) {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to delete contact.");
            return false;
        }
        if (contacts.isEmpty()) {
            System.out.println("Contact list is empty");
            return false;
        }
        Contact deleteContact = null;
        for (Contact contact : contacts) {
            if (contact.getFirstName().equals(firstName) && contact.getLastName().equals(lastName)) {
                deleteContact = contact;
                break;
            }
        }
        if (deleteContact != null) {
            contacts.remove(deleteContact);
            System.out.println(firstName + " " + lastName + " has been deleted");
            return true;
        } else {
            System.out.println("Contact not found");
            return false;
        }
    }

    public Contact findContactByFirstAndLastName(String firstName, String lastName) {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to search contacts.");
            return null;
        }
        if (contacts.isEmpty()) {
            System.out.println("Contact list is empty");
            return null;
        }
        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName) && contact.getLastName().equalsIgnoreCase(lastName)) {
                return contact;
            }
        }
        System.out.println("Contact not found");
        return null;
    }

    public Contact findContactByPhoneNumber(String number) {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to search contacts.");
            return null;
        }
        if (contacts.isEmpty()) {
            System.out.println("Contact list is empty");
            return null;
        }
        for (Contact contact : contacts) {
            if (contact.getPhoneNumber().contains(number)) {
                return contact;
            }
        }
        return null;
    }

    public void updateContact(String firstName, String lastName, String newFirstName, String newLastName, String newEmail, String newPhoneNumber) {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to update contact.");
            return;
        }
        if (contacts.isEmpty()) {
            System.out.println("Contact list is empty");
            return;
        }
        for (Contact contact : contacts) {
            if (contact.getFirstName().equals(firstName) && contact.getLastName().equals(lastName)) {
                contact.setFirstName(newFirstName);
                contact.setLastName(newLastName);
                contact.setEmail(newEmail);
                contact.setPhoneNumber(newPhoneNumber);
                return;
            }
        }
    }

    public void clearAllContacts() {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to clear contacts.");
            return;
        }
        if (contacts.isEmpty()) {
            System.out.println("Contact list is already empty");
        } else {
            contacts.clear();
            System.out.println("All contacts have been cleared");
        }
    }

    public void listAllContacts() {
        if (isLocked) {
            System.out.println("PhoneBook is locked. Unlock to view contacts.");
            return;
        }
        if (contacts.isEmpty()) {
            System.out.println("Contact list is empty in " + phoneBookName);
            return;
        }
        System.out.println("Contacts in " + phoneBookName + ":");
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public String getPhoneBookName() {
        return phoneBookName;
    }

    public int getTotalNumberOfContacts() {
        return contacts.size();
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void lockPhoneBook() {
        this.isLocked =  true;
        System.out.println(phoneBookName + " is locked");
    }


    public void unlockPhoneBook(String password) {
        if (this.password.equals(password)) {
            this.isLocked = false;
            System.out.println(phoneBookName + " is unlocked");
        } else {
            System.out.println("Wrong password for" + phoneBookName);
        }
    }

    public boolean getIsLocked() {
        return isLocked;
    }
}
