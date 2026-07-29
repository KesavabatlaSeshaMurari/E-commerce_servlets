package com.controller;

import java.io.IOException;

import com.dao.CartDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/RemoveFromCartServlet")
public class RemoveFromCartServlet extends HttpServlet {

	private static final long serialVersionUID = -8708528854621382386L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int cartId = Integer.parseInt(request.getParameter("cartId"));

        CartDAO dao = new CartDAO();
        dao.deleteCartItem(cartId);

        response.sendRedirect("CartServlet");
    }
}