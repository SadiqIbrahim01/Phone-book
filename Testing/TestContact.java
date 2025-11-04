
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestContact {


    @Test
    public void testConstructor() {
        Contact contact = new Contact("John", "Wick", "johnwick@assassins.com", "123456789");
    }

    @Test
    public void testToGetName() {
        Contact contact = new Contact("Jack", "Sparrow", "jack@pirate.com", "987654321");
        assertEquals("Jack" + " " + "Sparrow", contact.getName());

    }

    @Test
    public void testToGetEmail() {
        Contact contact = new Contact("Jackie", "Chan", "Jackie@actor.com", "987656541");
        assertEquals("Jackie@actor.com", contact.getEmail());
    }

    @Test
    public void testToGetPhoneNumber() {
        Contact contact = new Contact("Scarlett", "Johanssen", "Scarlett@actress.com", "98734598745");
        assertEquals("98734598745", contact.getPhoneNumber());
    }

}
