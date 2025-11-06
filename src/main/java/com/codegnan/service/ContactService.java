package com.codegnan.service;

import java.util.List;

import com.codegnan.model.Contact;

public interface ContactService {
	public String addContact(Contact contact);
	public Contact getContactById(int Contact_id);
	public Contact getContactByphonenumber(String phonenumber);
	public List<Contact> getAllcontacts();
	public String  updateContact(Contact contact);
	public String deletecontactByid(int contact_id);
	

}
