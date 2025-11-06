package com.codegnan.service;

import java.util.List;

import com.codegnan.DAO.ContactDao;
import com.codegnan.DAO.ContactDaoImpl;
import com.codegnan.model.Contact;

public class ContactServiceImpl implements ContactService{
	ContactDao dao=new ContactDaoImpl();

	@Override
	public String addContact(Contact contact) {
		return dao.save(contact);
	}

	@Override
	public Contact getContactById(int Contact_id) {
		return dao.findbyID(Contact_id);
	}

	@Override
	public Contact getContactByphonenumber(String phonenumber) {
		return dao.findbyNumber(phonenumber);
	}

	@Override
	public List<Contact> getAllcontacts() {
		return dao.findAll();
	}

	@Override
	public String updateContact(Contact contact) {
		return dao.update(contact);
	}

	@Override
	public String deletecontactByid(int contact_id) {
		return dao.deleteById(contact_id);
	}

}
