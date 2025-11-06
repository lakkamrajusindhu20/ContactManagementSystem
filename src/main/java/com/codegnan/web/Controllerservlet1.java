package com.codegnan.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.model.Contact;
import com.codegnan.service.ContactService;
import com.codegnan.service.ContactServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("*.do")
public class Controllerservlet1 extends HttpServlet {
	private static final long serialVersionUID = 1L;
	ContactService service=new ContactServiceImpl();
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String uri = request.getRequestURI();
		response.setContentType("text/html");
		// Handle lsit.do from menu.
		if (uri.endsWith("list.do")) {
			try (PrintWriter out = response.getWriter()) {
				List<Contact> contacts=service.getAllcontacts();
				if (contacts == null || contacts.isEmpty()) {
					out.println("<h3 style='color:blue align='center'>No Contact Found</h3>");
				}
				else {
					out.println("<html><body bgcolor='DDF7F3'><center><br><br>");
					out.println("<h2 style='color:green'>Contact List</h2>");
					out.println("<table border='1' cellpadding='10'");
					out.println("<tr style='background-color:lightgray'>"
							+ "<th>Contact_ID</th><th>Name</th><th>Phone_Number</th><th>Email</th><th>Address</th></tr>");
					for (Contact con:contacts) {
						out.println("<tr>");
						out.println("<td>" +con.getContact_Id() + "</td>");
						out.println("<td>" +con.getName() + "</td>");
						out.println("<td>" +con.getPhoneNumber()  + "</td>");
						out.println("<td>" + con.getEmail() + "</td>");
						out.println("<td>" + con.getAddress() + "</td>");
						out.println("<td>" + "<a href='editform.do?id=" + con.getContact_Id() + "'>Edit</a> | "
								+ "<form action='deleteform.do' method='post' style='display:inline;'>"
								+ "<input type='hidden' name='id' value='" + con.getContact_Id() + "'>"
								+ "<input type='submit' value='Delete' "
								+ "onclick=\"return confirm('Are you sure?')\">" + "</form></td>");
						out.println("</tr>");
					}
					out.println("</table></center></body></html>");
				}
			}
		} else {
			if (uri.endsWith("editform.do")) {
				int id = Integer.parseInt(request.getParameter("id"));
				Contact con = service.getContactById(id);
				try (PrintWriter out = response.getWriter()) {
					if (con == null) {
						forward("/notexists.html", request, response);
					} else {
						printEditForm(out, con);
					}
				}
			}
		}
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		String uri = request.getRequestURI();
		try (PrintWriter out = response.getWriter()) {
			if (uri.endsWith("addform.do")) {
				int cid = Integer.parseInt(request.getParameter("id"));
				String cname = request.getParameter("name");
				String phonenu=request.getParameter("phone");
				String email=request.getParameter("email");
				String addr=request.getParameter("addr");
				Contact con=new Contact(cid, cname, phonenu, email, addr);
				String status = service.addContact(con);
				redirectToPage(status, request, response);
			} else {
				if (uri.endsWith("searchform.do")) {
					int cid = Integer.parseInt(request.getParameter("id"));
					Contact con = service.getContactById(cid);
					if (con == null) {
						forward("/notexists.html", request, response);
					} else {
						out.println("<html><body bgcolor='DDF7E3'><center><br><br><table border='1'>");
						out.println("<tr><td>Contact ID</td><td>" + con.getContact_Id() + "</td></tr>");
						out.println("<tr><td>Contact name</td><td>" +con.getName()+ "</td></tr>");
						out.println("<tr><td>Phone Number</td><td>" + con.getPhoneNumber() + "</td></tr>");
						out.println("<tr><td>Email</td><td>" +con.getEmail()  + "</td></tr>");
						out.println("<tr><td>Address</td><td>" + con.getAddress() + "</td></tr>");
						out.println("</table></center></body></html>");
					}
				} else {
					if (uri.endsWith("deleteform.do")) {
						int cid = Integer.parseInt(request.getParameter("id"));
						String status = service.deletecontactByid(cid);
						redirectToPage(status, request, response);
					} else {
						if (uri.endsWith("update.do")) {
							int cid = Integer.parseInt(request.getParameter("id"));
							String cname = request.getParameter("name");
							String phonenu=request.getParameter("phone");
							String email=request.getParameter("email");
							String addr=request.getParameter("addr");
							Contact con=new Contact(cid, cname, phonenu, email, addr);
							String status = service.updateContact(con);
							redirectToPage(status, request, response);
						} else {
							if (uri.endsWith("editform.do")) {
								int cid = Integer.parseInt(request.getParameter("id"));
								Contact con = service.getContactById(cid);
								if (con == null) {
									forward("notexists.html", request, response);
								} else {
									printEditForm(out, con);
								}
							}
						}
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			try (PrintWriter out = response.getWriter()) {
				out.println("<h3 style='color:red'>Error Occured : " + e.getMessage() + "</h3>");
			}
		}
	}
	
	private void forward(String string, HttpServletRequest request, HttpServletResponse response) {
		RequestDispatcher rd = request.getRequestDispatcher(string);
			try {
				rd.forward(request, response);
			} catch (ServletException | IOException e) {
				e.printStackTrace();
			}
		
	}
	private void printEditForm(PrintWriter out, Contact con) {
		out.println("<html><body bgcolor='FAF1E4'><center>");
		out.println("<h2 style='color:blue'>EditContact</h2>");
		out.println("<form action='update.do' method='post'>");
		out.println("<table>");
		out.println("<tr><td>Contact_ID:</td><td><input type='text' name='id' value='"
		+ con.getContact_Id()+ "' readonly></td></tr>");
		out.println("<tr><td>Name:</td><td><input type='text' name='name' value='"
				+ con.getName() + "'></td></tr>");
		out.println("<tr><td>Phone Number:</td><td><input type='text' name='phone' value='"
				+ con.getPhoneNumber() + "'></td></tr>");
		out.println(
				"<tr><td>Email:</td><td><input type='text' name='email' value='"
		+ con.getEmail() + "'></td></tr>");
		out.println(
				"<tr><td>Address:</td><td><input type='text' name='addr' value='"
		+ con.getAddress()+ "'></td></tr>");
		out.println("<tr><td colspan='2' align='center'><input type='submit' "
		+ "value='Update'></td></tr>");
		out.println("</table></form></center></body></html>");
	}
	
	private void redirectToPage(String status, HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		switch (status.toLowerCase()) {
		case "success" -> forward("/success.html", request, response);
		case "failure" -> forward("/failure.html", request, response);
		case "existed" -> forward("/exsits.html", request, response);
		default -> forward("error.html", request, response);
		}
	}
}


