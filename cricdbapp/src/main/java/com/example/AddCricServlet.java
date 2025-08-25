package com.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ply_details/add")
public class AddCricServlet extends HttpServlet {
    private final CricDAO dao = new CricDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        String age = req.getParameter("age");
        String role = req.getParameter("role");

        if (name == null || name.isBlank() || age == null || age.isBlank() || role == null || role.isBlank()) {
            req.getSession().setAttribute("msg", "Name, Age, and Role are required.");
            resp.sendRedirect(req.getContextPath() + "/addCric.jsp");
            return;
        }

        try {
            int ageInt = Integer.parseInt(age);
            dao.addCric(name.trim(), ageInt, role.trim());
            // redirect to list after insert (PRG pattern)
            resp.sendRedirect(req.getContextPath() + "/cricket");
        } catch (NumberFormatException nfe) {
            req.getSession().setAttribute("msg", "Age must be a number.");
            resp.sendRedirect(req.getContextPath() + "/addCric.jsp");
        }
    }
}