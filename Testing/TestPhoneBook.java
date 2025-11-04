import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPhoneBook {

    @Test
    public void testAddContact() {
        PhoneBook phoneBook = new PhoneBook("phonebook name", "password");
        assertEquals(3, phoneBook.getContacts().size());
    }

    @Test
    public void testToAddMoreContacts() {
        PhoneBook phoneBook = new PhoneBook("phonebook name",  "password");
        assertEquals(3, phoneBook.getContacts().size());
    }

    @Test
    public void testToDeleteContact() {
        PhoneBook phoneBook = new PhoneBook("phonebook name",  "password");
        assertEquals(3, phoneBook.getContacts().size());
        phoneBook.deleteContact("leo", "messi");
        assertEquals(3, phoneBook.getContacts().size());
    }

    @Test
    public void testToFindContactByName() {
        PhoneBook phoneBook = new PhoneBook("phonebook name",  "password");
        Contact contact = new Contact("Sani", "Abacha", "sani@gmail.com", "654309854");
        phoneBook.addContact(contact);
        Contact found = phoneBook.findContactByFirstAndLastName("Sani",  "Abacha");
        assertNotNull(found);
        assertEquals("Sani", found.getFirstName());
        assertEquals("Abacha", found.getLastName());
    }

    @Test
    public void testToFindContactByPhoneNumber() {
        PhoneBook phoneBook = new PhoneBook("phonebook name",   "password");
        Contact contact = new Contact("Donald", "Trump", "donald@gmail.com", "6543987654");
        phoneBook.addContact(contact);
        Contact found = phoneBook.findContactByPhoneNumber("6543987654");
        assertNotNull(found);
        assertEquals("Donald", found.getFirstName());
        assertEquals("Trump", found.getLastName());
    }

    @Test
    public void testTogetNumberOfContacts() {
        PhoneBook phoneBook = new PhoneBook("phonebook name",  "password");
        Contact contact1 = new Contact("John", "Cena", "jogn@gmail.com", "56743987738");
        Contact contact2 = new Contact("Roman", "Reigns", "roman@gmail.com", "5674765538");
        phoneBook.addContact(contact1);
        phoneBook.addContact(contact2);
        assertEquals(5, phoneBook.getContacts().size());
    }

    @Test
    public void testToClearContacts() {
        PhoneBook phoneBook = new PhoneBook("phonebook name",   "password");
        assertEquals(3, phoneBook.getContacts().size());
        phoneBook.clearAllContacts();
        assertEquals(0, phoneBook.getContacts().size());
    }

}
