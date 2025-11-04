import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TestUser {

    @Test
    public void testToCreateUser() {
        User user = new User("UserName", "UserEmail", "UserPhone");
        assertNotNull(user);
    }

    @Test
    public void testThatUserCanCreatePhoneBook() {
        User user = new User("UserName", "UserEmail", "UserPhone");
        user.createPhoneBook("WorkBook", "1234");
        assertEquals(1, user.getPhoneBooks().size());
    }

    @Test
    public void testThatUserCanHaveMultiplePhoneBooks() {
        User user = new User("UserName", "UserEmail", "UserPhone");
        user.createPhoneBook("Book1", "123");
        user.createPhoneBook("Book2", "123");
        user.createPhoneBook("Book3", "123");
        assertEquals(3, user.getPhoneBooks().size());
    }

    @Test
    public void testThatUserCanAddContactInPhoneBook() {
        User user = new User("UserName", "UserEmail", "UserPhone");
        user.createPhoneBook("WorkBook", "1234");
        user.addContactToPhoneBook("WorkBook", "Alice", "Johnson", "alice@gmail.com", "236756598");

        PhoneBook workBook = user.getPhoneBooks().get(0);
        assertEquals(4, workBook.getTotalNumberOfContacts());
    }

    @Test
    public void testThatUserCanUpdateContactInPhoneBook() {
        User user = new User("UserName", "UserEmail", "UserPhone");
        user.createPhoneBook("WorkBook", "1234");
        user.addContactToPhoneBook("WorkBook", "travis", "scott", "travis@gmail.com", "123456789");

        user.updateContactInPhoneBook(
                "WorkBook",
                "travis", "scott",
                "trav", "scottie",
                "trav@gmail.com",
                "1112223334"
        );

        PhoneBook workBook = user.getPhoneBooks().get(0);
        Contact updated = workBook.findContactByFirstAndLastName("trav", "scottie");

        assertNotNull(updated);
        assertEquals("trav", updated.getFirstName());
        assertEquals("scottie", updated.getLastName());
        assertEquals("trav@gmail.com", updated.getEmail());
        assertEquals("1112223334", updated.getPhoneNumber());
    }

    @Test
    public void testThatUserCanListAllContactsInPhoneBook() {
        User user = new User("UserName", "UserEmail", "UserPhone");
        user.createPhoneBook("WorkBook", "2222");

        user.addContactToPhoneBook("WorkBook", "Travis", "Scott", "trav@gmail.com", "1112223334");
        user.addContactToPhoneBook("WorkBook", "Kendrick", "Lamar", "kenny@gmail.com", "9998887777");

        PhoneBook workBook = user.getPhoneBooks().get(0);
        assertEquals(5, workBook.getTotalNumberOfContacts()); // 3 default + 2 added
    }

    @Test
    public void testThatLockedPhoneBookBlocksAddingContact() {
        User user = new User("UserName", "email", "123");
        user.createPhoneBook("WorkBook", "1234");

        user.lockPhoneBook("WorkBook");

        user.addContactToPhoneBook("WorkBook", "Alice", "Johnson", "a@gmail.com", "123");

        PhoneBook workBook = user.getPhoneBooks().get(0);
        assertEquals(3, workBook.getTotalNumberOfContacts()); // still default 3
    }

    @Test
    public void testThatLockedPhoneBookBlocksUpdate() {
        User user = new User("UserName", "email", "123");
        user.createPhoneBook("WorkBook", "1234");

        user.lockPhoneBook("WorkBook");

        user.updateContactInPhoneBook("WorkBook", "John", "Doe",
                "New", "Name", "new@gmail.com", "555");

        PhoneBook workBook = user.getPhoneBooks().get(0);
        assertNull(workBook.findContactByFirstAndLastName("New", "Name"));
    }

    @Test
    public void testThatLockedPhoneBookBlocksDelete() {
        User user = new User("UserName", "email", "123");
        user.createPhoneBook("WorkBook", "1234");

        user.lockPhoneBook("WorkBook");

        user.deleteContactFromPhoneBook("WorkBook", "John", "Doe"); // default contact

        PhoneBook workBook = user.getPhoneBooks().get(0);
        assertEquals(3, workBook.getTotalNumberOfContacts());
    }

}
