package com.controller;

import java.io.IOException;

import com.dao.CartDAO;
import com.model.Cart;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {

	private static final long serialVersionUID = -7111545531786470503L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession(false);

		if(session == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		User user = (User) session.getAttribute("user");

		if(user == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		int userId = user.getUserId();

		int productId = Integer.parseInt(request.getParameter("productId"));

		Cart cart = new Cart();
		cart.setUserId(userId);
		cart.setProductId(productId);
		cart.setQuantity(1);

		CartDAO dao = new CartDAO();
		dao.addToCart(cart);

		response.sendRedirect("ProductServlet");
		System.out.println("User in session: " + user);
	}
}