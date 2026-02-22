package ex2.controller;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import ex2.model.ContactBean;
/**
 * Servlet implementation class ContactServlet
 */
@WebServlet("/ContactServlet")
public class ContactServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public ContactServlet() {
        super();
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
		// Récupération des données du formulaire
        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String message = request.getParameter("message");
     // Création du Bean
        ContactBean contact = new ContactBean();
        contact.setNom(nom);
        contact.setEmail(email);
        contact.setMessage(message);

        // Stocker le bean dans la requête
        request.setAttribute("contact", contact);

        //Redirection vers contactForm.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("ContactForm.jsp");
        dispatcher.forward(request, response);
	}

}
