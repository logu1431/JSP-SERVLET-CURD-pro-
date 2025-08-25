package com.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cricket/delete")
public class DeleteCricServlet extends HttpServlet {
    private final CricDAO dao = new CricDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String idStr = req.getParameter("id");
        if (idStr == null || idStr.isBlank()) {
            req.getSession().setAttribute("msg", "Player ID is required.");
            resp.sendRedirect(req.getContextPath() + "/listCric.jsp");
            return;
        }
        try {
            int id = Integer.parseInt(idStr);
            dao.deleteCric(id);
            req.getSession().setAttribute("msg", "Player deleted successfully.");
        } catch (NumberFormatException e) {
            req.getSession().setAttribute("msg", "Invalid Player ID.");
        }
        resp.sendRedirect(req.getContextPath() + "/cricket");
    }
}