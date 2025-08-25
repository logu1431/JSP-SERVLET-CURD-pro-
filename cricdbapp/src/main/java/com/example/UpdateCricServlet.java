package com.example;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/cricket/update")
public class UpdateCricServlet extends HttpServlet {
	private final CricDAO dao = new CricDAO();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		String idStr = req.getParameter("id");
		String name = req.getParameter("name");
		String ageStr = req.getParameter("age");
		String role = req.getParameter("role");

		if (idStr == null || idStr.isBlank() ||
			name == null || name.isBlank() ||
			ageStr == null || ageStr.isBlank() ||
			role == null || role.isBlank()) {
			req.getSession().setAttribute("msg", "All fields are required.");
			resp.sendRedirect(req.getContextPath() + "/UpdateCric.jsp");
			return;
		}

		try {
			int id = Integer.parseInt(idStr);
			int age = Integer.parseInt(ageStr);
			dao.updateCric(id, name.trim(), age, role.trim());
			req.getSession().setAttribute("msg", "Player updated successfully.");
			resp.sendRedirect(req.getContextPath() + "/cricket");
		} catch (NumberFormatException e) {
			req.getSession().setAttribute("msg", "ID and Age must be numbers.");
			resp.sendRedirect(req.getContextPath() + "/UpdateCric.jsp");
		}
	}
}
