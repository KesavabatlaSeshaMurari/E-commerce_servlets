package com.controller;

import java.io.IOException;
import java.util.List;

import com.dao.CartDAO;
import com.model.Cart;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/CartServlet")
public class CartServlet extends HttpServlet {

	private static final long serialVersionUID = -1369395604379235019L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if(session == null){
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("user");

        if(user == null){
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getUserId();

        CartDAO dao = new CartDAO();

        List<Cart> cartList = dao.getCartByUser(userId);

        request.setAttribute("cartList", cartList);

        request.getRequestDispatcher("cart.jsp").forward(request, response);
        System.out.println("Session user = " + session.getAttribute("user"));
    }
}