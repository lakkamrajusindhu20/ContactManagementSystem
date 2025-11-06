package com.codegnan.DAO;

import java.util.List;

import com.codegnan.model.Contact;


public interface ContactDao {
	public String save(Contact contact);
	public Contact findbyID(int Contact_Id);
	public Contact findbyNumber(String Phonenumber);
	public List<Contact> findAll();
	public String update(Contact contact );
	public String deleteById(int Contact_id);
}
