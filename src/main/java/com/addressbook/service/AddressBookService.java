package com.addressbook.service;
import com.addressbook.model.Contact;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private final List<Contact> contacts = new ArrayList<>();

    public Contact addContact(Contact person) {
        contacts.add(person);
        return person;
    }

    public List<Contact> getContacts() {
        return contacts;
    }
}