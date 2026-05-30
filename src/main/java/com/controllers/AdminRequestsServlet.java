package com.controllers;


import java.io.IOException;
import java.util.List;

import com.dao.ContactDAO;
import com.model.ContactRequest;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/admin/contactus/requests")
public class AdminRequestsServlet extends HttpServlet {

    private final ContactDAO contactDAO = new ContactDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<ContactRequest> activeRequests = contactDAO.getActiveRequests();
        List<ContactRequest> archivedRequests = contactDAO.getArchivedRequests();

        req.setAttribute("activeRequests", activeRequests);
        req.setAttribute("archivedRequests", archivedRequests);

        req.getRequestDispatcher("/WEB-INF/views/admin-requests.jsp").forward(req, resp);
    }
}
