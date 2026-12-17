import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.BeforeEach;

import java.util.NoSuchElementException;

public class ContactServiceTest {

    private ContactService test;

    @BeforeEach
    public void setUp() {
        test = new ContactService();
    }

    @Test
    public void testAddContact() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertEquals("Chris", test.getContact("1").getFirstName());
    }

    @Test
    public void testDupContactId() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        Contact contact2 = new Contact("1", "Melissa", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.addContact(contact2));
        assertEquals("Chris", test.getContact("1").getFirstName());
    }

    @Test
    public void testNullContact() {
        assertThrows(IllegalArgumentException.class, () -> test.addContact(null));
    }

    @Test
    public void testDeleteContact() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        test.deleteContact("1");
        assertNull(test.getContact("1"));
    }

    @Test
    public void testDeleteInvalidContact() {
        assertThrows(NoSuchElementException.class, () -> test.deleteContact("12"));
    }

    // First name tests
    @Test
    public void testUpdateFirstName() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        test.updateFirstName("1", "John");
        assertEquals("John", test.getContact("1").getFirstName());
    }

    @Test
    public void testUpdateInvalidContactId() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(NoSuchElementException.class, () -> test.updateFirstName("2",
                "Mike"));
    }

    @Test
    public void testUpdateInvalidFirstName() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updateFirstName("1",
                "Christopherrrrrrrrr"));
        assertEquals("Chris", test.getContact("1").getFirstName());
    }

    @Test
    public void testUpdateNullFirstName() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updateFirstName("1",
                null));
        assertEquals("Chris", test.getContact("1").getFirstName());
    }


    // Last name tests
    @Test
    public void testUpdateLastName() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        test.updateLastName("1", "Smith");
        assertEquals("Smith", test.getContact("1").getLastName());
    }

    @Test
    public void testUpdateInvalidLastName() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updateLastName("1",
                "SmithSmithSmithSmithSmith"));
        assertEquals("Natale", test.getContact("1").getLastName());
    }

    @Test
    public void testUpdateNullLastName() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updateLastName("1",
                null));
        assertEquals("Natale", test.getContact("1").getLastName());
    }

    @Test
    public void testUpdateLastNameInvalidId() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(NoSuchElementException.class, () -> test.updateLastName("2",
                "Johnson"));
    }

    // Phone Number Tests
    @Test
    public void testUpdatePhoneNumber() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        test.updatePhoneNumber("1", "8603456789");
        assertEquals("8603456789", test.getContact("1").getPhoneNumber());
    }

    @Test
    public void testUpdateInvalidPhoneNumber() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updatePhoneNumber("1",
                "20345698678"));
        assertEquals("2038235200", test.getContact("1").getPhoneNumber());
    }

    @Test
    public void testUpdateShortPhoneNumber() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updatePhoneNumber("1",
                "2034569"));
        assertEquals("2038235200", test.getContact("1").getPhoneNumber());
    }

    @Test
    public void testUpdatePhoneNumberWithLetters() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updatePhoneNumber("1",
                "2o382e52oo"));
        assertEquals("2038235200", test.getContact("1").getPhoneNumber());
    }

    @Test
    public void testUpdateNullPhoneNumber() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updatePhoneNumber("1",
                null));
        assertEquals("2038235200", test.getContact("1").getPhoneNumber());
    }

    @Test
    public void testUpdatePhoneNumberInvalidId() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(NoSuchElementException.class, () -> test.updatePhoneNumber("2",
                "2038956785"));
    }

    // Address tests

    @Test
    public void testUpdateAddress() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        test.updateAddress("1", "43 Main st");
        assertEquals("43 Main st", test.getContact("1").getAddress());
    }

    @Test
    public void testUpdateInvalidAddress() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updateAddress("1",
                "4562034569888 east west main st"));
        assertEquals("1 Scott ln", test.getContact("1").getAddress());
    }

    @Test
    public void testUpdateNullAddress() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(IllegalArgumentException.class, () -> test.updateAddress("1",
                null));
        assertEquals("1 Scott ln", test.getContact("1").getAddress());
    }

    @Test
    public void testUpdateAddressInvalidId() {
        Contact contact1 = new Contact("1", "Chris", "Natale",
                "2038235200", "1 Scott ln");
        test.addContact(contact1);
        assertThrows(NoSuchElementException.class, () -> test.updateAddress("2",
                "20 main st"));
    }

}


