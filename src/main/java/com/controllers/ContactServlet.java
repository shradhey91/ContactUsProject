package com.controllers;

import java.io.IOException;

import com.dao.ContactDAO;
import com.model.ContactRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/contactus")
public class ContactServlet extends HttpServlet {

    private final ContactDAO contactDAO = new ContactDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String message = req.getParameter("message");

        ContactRequest contact = new ContactRequest(name, email, null, message);
        boolean saved = contactDAO.saveContact(contact);

        if (saved) {
            req.setAttribute("success", "Your message has been sent successfully!");
        } else {
            req.setAttribute("error", "Something went wrong. Please try again.");
        }

        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
