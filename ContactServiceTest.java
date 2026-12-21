package contactservice;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    @Test
    void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact(
            "123", "John", "Smith",
            "1234567890", "123 Main Street");

        service.addContact(contact);

        assertEquals(contact, service.getContact("123"));
    }

    @Test
    void testAddDuplicateContact() {
        ContactService service = new ContactService();

        Contact first = new Contact(
            "123", "John", "Smith",
            "1234567890", "123 Main Street");

        Contact second = new Contact(
            "123", "Jane", "Doe",
            "0987654321", "456 Oak Street");

        service.addContact(first);

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(second));
    }

    @Test
    void testAddNullContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(null));
    }

    @Test
    void testDeleteContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
            "123", "John", "Smith",
            "1234567890", "123 Main Street");

        service.addContact(contact);
        service.deleteContact("123");

        assertNull(service.getContact("123"));
    }

    @Test
    void testDeleteNonexistentContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class,
            () -> service.deleteContact("999"));
    }

    @Test
    void testUpdateContact() {
        ContactService service = new ContactService();

        Contact contact = new Contact(
            "123", "John", "Smith",
            "1234567890", "123 Main Street");

        service.addContact(contact);

        service.updateContact(
            "123", "Jane", "Doe",
            "0987654321", "456 Oak Street");

        Contact updated = service.getContact("123");

        assertEquals("Jane", updated.getFirstName());
        assertEquals("Doe", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("456 Oak Street", updated.getAddress());
        assertEquals("123", updated.getContactId());
    }

    @Test
    void testUpdateNonexistentContact() {
        ContactService service = new ContactService();

        assertThrows(IllegalArgumentException.class,
            () -> service.updateContact(
                "999", "Jane", "Doe",
                "0987654321", "456 Oak Street"));
    }
}



