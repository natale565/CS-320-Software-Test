import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ContactTest {

    @Test
    public void testValidContact() {
        Contact test1 = new Contact("1", "Chris",
                "Natale", "2038235200", "1 Scott ln");
        assertEquals("1", test1.getContactId());
        assertEquals("Chris", test1.getFirstName());
        assertEquals("Natale", test1.getLastName());
        assertEquals("2038235200", test1.getPhoneNumber());
        assertEquals("1 Scott ln", test1.getAddress());
    }

    @Test
    public void testInvalidContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678987",
                    "Chris", "Natale", "2038235200", "1 Scott ln");
        });
    }

    @Test
    public void testNullContactId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null,
                    "Chris", "Natale", "2038235200", "1 Scott ln");
        });
    }

    // First name tests
    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "christophererrr",
                    "Natale", "2038235200", "1 Scott Ln");
        });
    }

    @Test
    public void testNullFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", null,
                    "Natale", "2038235200", "1 Scott Ln");
        });
    }

    // last name tests
    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Naaaataleeeee", "2038235200", "1 Scott Ln");
        });
    }

    @Test
    public void testNullLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    null, "2038235200", "1 Scott Ln");
        });
    }

    // phone number tests
    @Test
    public void testInvalidPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Natale", "20382352000", "1 Scott Ln");
        });
    }

    @Test
    public void testNullPhoneNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Natale", null, "1 Scott Ln");
        });
    }

    @Test
    public void testShortNumber() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Natale", "203823520", "1 Scott Ln");
        });
    }

    @Test
    public void testPhoneNumberWithLetters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Natale", "20382fg520", "1 Scott Ln");
        });
    }

    // Address tests
    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Natale", "2038235200", "1 ScottScottScottScottLnLnLnLnLnLNLnLn");
        });
    }

    @Test
    public void testNullAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "chris",
                    "Natale", "2038235200", null);
        });
    }

    // First name tests
    @Test
    public void testSetFirstName() {
        Contact test1 = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        test1.setFirstName("John");
        assertEquals("John", test1.getFirstName());
    }

    @Test
    public void testSetInvalidFirstName() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setFirstName("Christopherrrtt"));
        assertEquals("Chris", test.getFirstName());
    }

    @Test
    public void testSetNullFirstName() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setFirstName(null));
        assertEquals("Chris", test.getFirstName());
    }


    // Last name tests
    @Test
    public void testSetLastName() {
        Contact test1 = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        test1.setLastName("Smith");
        assertEquals("Smith", test1.getLastName());
    }

    @Test
    public void testSetInvalidLastName() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setLastName("Naaataaaaleee"));
        assertEquals("Natale", test.getLastName());
    }

    @Test
    public void testSetNullLastName() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setLastName(null));
        assertEquals("Natale", test.getLastName());
    }

    // Phone number tests
    @Test
    public void testSetPhoneNumber() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        test.setPhoneNumber("2035983456");
        assertEquals("2035983456", test.getPhoneNumber());
    }

    @Test
    public void testSetInvalidPhoneNumber() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setPhoneNumber("20345698679"));
        assertEquals("2038235200", test.getPhoneNumber());
    }

    @Test
    public void testSetShortNumber() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setPhoneNumber("203823520"));
        assertEquals("2038235200", test.getPhoneNumber());
    }


    @Test
    public void testSetNullPhoneNumber() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setPhoneNumber(null));
        assertEquals("2038235200", test.getPhoneNumber());

    }

    @Test
    public void testSetPhoneNumberWithLetters() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setPhoneNumber("203t23d200"));
        assertEquals("2038235200", test.getPhoneNumber());
    }

    // Address tests
    @Test
    public void testSetAddress() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        test.setAddress("55 bishop dr");
        assertEquals("55 bishop dr", test.getAddress());
    }

    @Test
    public void testSetInvalidAddress() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setAddress("1234545 very long address drive"));
        assertEquals("1 Scott ln", test.getAddress());
    }

    @Test
    public void testSetNullAddress() {
        Contact test = new Contact("1", "Chris", "Natale", "2038235200", "1 Scott ln");
        assertThrows(IllegalArgumentException.class, () -> test.setAddress(null));
        assertEquals("1 Scott ln", test.getAddress());
    }
}