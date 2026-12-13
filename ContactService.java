import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public synchronized void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("contact is required");
        }
        String contactId = contact.getContactId();
        if (contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("contactId must be unique");
        }
        contacts.put(contactId, contact);
    }

    public synchronized void deleteContact(String contactId) {
        Contact removed = contacts.remove(contactId);
        if (removed == null) {
            throw new IllegalArgumentException("contact not found: " + contactId);
        }
    }

    /** Updates each non-null field; null values leave existing fields unchanged. */
    public synchronized void updateContact(String contactId, String firstName, String lastName,
                                           String phone, String address) {
        Contact existing = contacts.get(contactId);
        if (existing == null) {
            throw new IllegalArgumentException("contact not found: " + contactId);
        }

        if (firstName == null && lastName == null && phone == null && address == null) {
            throw new IllegalArgumentException("at least one contact field must be provided");
        }

        // Null means unchanged. Validate the complete replacement state before changing the stored object.
        String nextFirstName = firstName == null ? existing.getFirstName() : firstName;
        String nextLastName = lastName == null ? existing.getLastName() : lastName;
        String nextPhone = phone == null ? existing.getPhone() : phone;
        String nextAddress = address == null ? existing.getAddress() : address;
        Contact validated = new Contact(contactId, nextFirstName, nextLastName, nextPhone, nextAddress);

        if (firstName != null) {
            existing.setFirstName(validated.getFirstName());
        }
        if (lastName != null) {
            existing.setLastName(validated.getLastName());
        }
        if (phone != null) {
            existing.setPhone(validated.getPhone());
        }
        if (address != null) {
            existing.setAddress(validated.getAddress());
        }
    }

    public synchronized Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("contact not found: " + contactId);
        }
        return contact;
    }

    public synchronized int size() {
        return contacts.size();
    }
}
