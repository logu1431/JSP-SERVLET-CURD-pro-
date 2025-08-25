package com.example;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cricket")
public class ListCricServlet extends HttpServlet {
    private final CricDAO dao = new CricDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    List<Cric> cricList = dao.listCric();
    req.setAttribute("cricList", cricList);
    req.getRequestDispatcher("/listCric.jsp").forward(req, resp);
    }
}
