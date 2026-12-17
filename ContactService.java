import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class ContactService {
    private final Map<String, Contact> contactHashMap = new HashMap<>();

    public void addContact(Contact contact) {

        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        if (contactHashMap.putIfAbsent(contact.getContactId(), contact) != null) {
            throw new IllegalArgumentException("Contact ID already exists");
        }
    }

    public Contact getContact(String id) {
        return contactHashMap.get(id);

    }

    public void deleteContact(String id) {

        if (contactHashMap.remove(id) == null) {
            throw new NoSuchElementException("ID does not exist");
        }
    }

    private Contact findContact(String contactID) {
        Contact contact = contactHashMap.get(contactID);
        if (contact == null) {
            throw new NoSuchElementException("Contact does not exist");
        }
        return contact;
    }

    public void updateFirstName(String id, String firstName) {
        Contact contact = findContact(id);

        contact.setFirstName(firstName);
    }

    public void updateLastName(String id, String lastName) {
        Contact contact = findContact(id);

        contact.setLastName(lastName);
    }

    public void updatePhoneNumber(String id, String phoneNumber) {
        Contact contact = findContact(id);

        contact.setPhoneNumber(phoneNumber);
    }

    public void updateAddress(String id, String address) {
        Contact contact = findContact(id);

        contact.setAddress(address);
    }

}
