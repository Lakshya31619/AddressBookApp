package com.addressbook.service;

import com.addressbook.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    //UC5 Feature
    private final List<Contact> contacts = new ArrayList<>();

    public Contact addContact(Contact contact) {
        contacts.add(contact);
        return contact;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    // UC3 Feature
    public Contact editContact(String firstName, Contact updatedContact) {

        for (Contact contact : contacts) {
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

    // UC4 Feature
    public boolean deleteContact(String firstName) {

        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(firstName)) {
                contacts.remove(contact);
                return true;
            }
        }

        return false;
    }
}