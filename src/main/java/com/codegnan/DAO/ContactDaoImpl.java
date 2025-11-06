package com.codegnan.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.connectionfactory.ConnectionFactory;
import com.codegnan.model.Contact;

public class ContactDaoImpl implements ContactDao{

	@Override
	public String save(Contact contact) {
		 String status = "failure";
		 String sqlquery="insert into Contacttable(contact_id,contact_name,Phone_number,Email,Address) values(?,?,?,?,?)";
		 try {
			 if(findbyID(contact.getContact_Id())==null) {
				 try (Connection connection = ConnectionFactory.getConnection();
	                     PreparedStatement pst = connection.prepareStatement(sqlquery)) {
					 pst.setInt(1, contact.getContact_Id());
						pst.setString(2, contact.getName());
						pst.setString(3, contact.getPhoneNumber());
						pst.setString(4,contact.getEmail());
						pst.setString(5, contact.getAddress());
						if (pst.executeUpdate() == 1) {
	                        status = "success";
	                    }
	                }
	            } else {
	                status = "existed";
	            }
		 }catch (Exception e) {
	            e.printStackTrace();
	        }
		return status;
	}

	@Override
	public Contact findbyID(int Contact_Id) {
		Contact contact=null;
		 String sqlquery = "select * from contacttable where contact_id=?";
		 try (Connection connection = ConnectionFactory.getConnection();
                 PreparedStatement pst = connection.prepareStatement(sqlquery)) {
			 pst.setInt(1, Contact_Id);
	            ResultSet rs = pst.executeQuery();
	            if (rs.next()) {
	            	contact=new Contact();
	            	contact.setContact_Id(rs.getInt("contact_id"));
	            	contact.setName(rs.getString("contact_name"));
	            	contact.setPhoneNumber(rs.getString("Phone_number"));
	            	contact.setEmail(rs.getString("Email"));
	            	contact.setAddress(rs.getString("Address"));
	            	
	            }
			 
		 } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return contact;
	}

	@Override
	public Contact findbyNumber(String phonenumber) {
		Contact contact=null;
		String sql="select*from contacttable where Phone_number=?";
		 try (Connection connection = ConnectionFactory.getConnection();
                 PreparedStatement pst = connection.prepareStatement(sql)) {
			 pst.setString(1,phonenumber);
	            ResultSet rs = pst.executeQuery();
	            if (rs.next()) {
	            	contact=new Contact();
	            	contact.setContact_Id(rs.getInt("contact_id"));
	            	contact.setName(rs.getString("contact_name"));
	            	contact.setPhoneNumber(rs.getString("Phone_number"));
	            	contact.setEmail(rs.getString("Email"));
	            	contact.setAddress(rs.getString("Address"));
	            	
	            }
			 
		 } catch (SQLException e) {
			e.printStackTrace();
		}
		return contact;
	}

	@Override
	public List<Contact> findAll() {
		List<Contact> contacts=new ArrayList<>();
		String sql = "select * from contacttable";
        try (Connection connection = ConnectionFactory.getConnection();
             PreparedStatement pst = connection.prepareStatement(sql)) {
        	ResultSet rs = pst.executeQuery() ;
                while (rs.next()) {
                	Contact contact=new Contact();
                	contact.setContact_Id(rs.getInt("contact_id"));
	            	contact.setName(rs.getString("contact_name"));
	            	contact.setPhoneNumber(rs.getString("Phone_number"));
	            	contact.setEmail(rs.getString("Email"));
	            	contact.setAddress(rs.getString("Address"));
	            	contacts.add(contact);
                }
        	
        } catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return contacts;
	}

	@Override
	public String update(Contact contact) {
		String status="failure";
		String sql="update  Contacttable set contact_name=?,Phone_number=?,Email=?,Address=? where contact_id=? ";
		try (Connection connection = ConnectionFactory.getConnection();
	             PreparedStatement pst = connection.prepareStatement(sql)) {
			pst.setString(1, contact.getName());
			pst.setString(2, contact.getPhoneNumber());
			pst.setString(3,contact.getEmail());
			pst.setString(4, contact.getAddress());
			pst.setInt(5, contact.getContact_Id());
			if (pst.executeUpdate() == 1) {
                status = "success";
            }
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return status;
	}

	@Override
	public String deleteById(int Contact_id) {
		String status="failure";
		String sql="delete from contacttable where contact_id=?";
		try (Connection connection = ConnectionFactory.getConnection();
	             PreparedStatement pst = connection.prepareStatement(sql)) {
			pst.setInt(1,Contact_id);
			if (pst.executeUpdate() == 1) {
                status = "success";
            }
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return status;
	}

	
	

}
