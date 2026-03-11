package com.addressbook.service;

import com.addressbook.model.Contact;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AddressBookService {

    private final List<Contact> contactList = new ArrayList<>();

    public Contact addContact(Contact contact) {
        contactList.add(contact);
        return contact;
    }

    public List<Contact> getAllContacts() {
        return contactList;
    }
}