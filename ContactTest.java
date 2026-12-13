import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ContactTest {
    private static final String ID = "C123456789";
    private static final String FIRST = "Cynthia";
    private static final String LAST = "Turner";
    private static final String PHONE = "5551234567";
    private static final String ADDRESS = "100 Main Street";

    @Test
    void constructorStoresValidContactFields() {
        Contact contact = new Contact(ID, FIRST, LAST, PHONE, ADDRESS);

        assertEquals(ID, contact.getContactId());
        assertEquals(FIRST, contact.getFirstName());
        assertEquals(LAST, contact.getLastName());
        assertEquals(PHONE, contact.getPhone());
        assertEquals(ADDRESS, contact.getAddress());
    }

    @Test
    void acceptsMaximumLengthValues() {
        Contact contact = new Contact("1234567890", "1234567890", "1234567890",
                "0123456789", "123456789012345678901234567890");

        assertEquals(10, contact.getContactId().length());
        assertEquals(10, contact.getFirstName().length());
        assertEquals(10, contact.getLastName().length());
        assertEquals(30, contact.getAddress().length());
    }

    @Test
    void rejectsNullContactId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, FIRST, LAST, PHONE, ADDRESS));
    }

    @Test
    void rejectsBlankContactId() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(" ", FIRST, LAST, PHONE, ADDRESS));
    }

    @Test
    void rejectsContactIdLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", FIRST, LAST, PHONE, ADDRESS));
    }

    @Test
    void rejectsNullFirstName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, null, LAST, PHONE, ADDRESS));
    }

    @Test
    void rejectsFirstNameLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "12345678901", LAST, PHONE, ADDRESS));
    }

    @Test
    void rejectsNullLastName() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, null, PHONE, ADDRESS));
    }

    @Test
    void rejectsLastNameLongerThanTenCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, "12345678901", PHONE, ADDRESS));
    }

    @Test
    void rejectsNullPhone() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, null, ADDRESS));
    }

    @Test
    void rejectsPhoneWithFewerThanTenDigits() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, "123456789", ADDRESS));
    }

    @Test
    void rejectsPhoneWithMoreThanTenDigits() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, "12345678901", ADDRESS));
    }

    @Test
    void rejectsPhoneContainingNonDigits() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, "555-123-456", ADDRESS));
    }

    @Test
    void rejectsNullAddress() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, PHONE, null));
    }

    @Test
    void rejectsAddressLongerThanThirtyCharacters() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, FIRST, LAST, PHONE, "1234567890123456789012345678901"));
    }

    @Test
    void settersUpdateFieldsAndKeepContactIdUnchanged() {
        Contact contact = new Contact(ID, FIRST, LAST, PHONE, ADDRESS);
        contact.setFirstName("Taylor");
        contact.setLastName("Morgan");
        contact.setPhone("2125550100");
        contact.setAddress("25 Oak Avenue");

        assertEquals(ID, contact.getContactId());
        assertEquals("Taylor", contact.getFirstName());
        assertEquals("Morgan", contact.getLastName());
        assertEquals("2125550100", contact.getPhone());
        assertEquals("25 Oak Avenue", contact.getAddress());
    }

    @Test
    void settersRejectInvalidValues() {
        Contact contact = new Contact(ID, FIRST, LAST, PHONE, ADDRESS);

        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }
}
