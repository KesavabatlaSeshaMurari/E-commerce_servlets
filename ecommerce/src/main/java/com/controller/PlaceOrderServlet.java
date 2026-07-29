package com.controller;

import java.io.IOException;

import com.dao.OrderDAO;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/PlaceOrderServlet")
public class PlaceOrderServlet extends HttpServlet {

	private static final long serialVersionUID = 1996572323268267526L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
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

        OrderDAO dao = new OrderDAO();

        boolean status = dao.placeOrder(userId);

        if(status){
            response.sendRedirect("OrderHistoryServlet");
        }else{
            response.sendRedirect("cart.jsp?error=1");
        }
    }
}