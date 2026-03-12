package com.addressbook.service;
import com.addressbook.model.AddressBook;
import com.addressbook.model.Contact;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AddressBookService {

    // UC6
    private final Map<String, AddressBook> addressBooks = new HashMap<>();

    public String createAddressBook(String name) {

        if (addressBooks.containsKey(name)) {
            return "AddressBook already exists";
        }

        addressBooks.put(name, new AddressBook());
        return "AddressBook created successfully";
    }

    // UC5
    public Contact addContact(String bookName, Contact contact) {

        AddressBook book = addressBooks.get(bookName);

        if (book == null) {
            return null;
        }

        book.getContacts().add(contact);
        return contact;
    }

    public List<Contact> getContacts(String bookName) {

        AddressBook book = addressBooks.get(bookName);

        if (book == null) {
            return null;
        }

        return book.getContacts();
    }

    // UC3
    public Contact editContact(String bookName, String firstName, Contact updatedContact) {

        AddressBook book = addressBooks.get(bookName);

        if (book == null) {
            return null;
        }

        for (Contact contact : book.getContacts()) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {

                contact.setLastName(updatedContact.getLastName());
                contact.setAddress(updatedContact.getAddress());
                contact.setCity(updatedContact.getCity());
                contact.setState(updatedContact.getState());
                contact.setZip(updatedContact.getZip());
                contact.setPhoneNumber(updatedContact.getPhoneNumber());
                contact.setEmail(updatedContact.getEmail());

                return contact;
            }
        }

        return null;
    }

    // UC4
    public boolean deleteContact(String bookName, String firstName) {

        AddressBook book = addressBooks.get(bookName);

        if (book == null) {
            return false;
        }

        for (Contact contact : book.getContacts()) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                book.getContacts().remove(contact);
                return true;
            }
        }

        return false;
    }
}