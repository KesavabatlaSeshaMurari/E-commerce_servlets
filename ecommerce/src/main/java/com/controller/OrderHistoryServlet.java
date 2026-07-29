package com.controller;

import java.io.IOException;
import java.util.List;

import com.dao.OrderDAO;
import com.model.Order;
import com.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderHistoryServlet")
public class OrderHistoryServlet extends HttpServlet {

 
	private static final long serialVersionUID = -7951527256112397847L;

 protected void doGet(HttpServletRequest request, HttpServletResponse response)
         throws ServletException, IOException {

     HttpSession session = request.getSession();

     User user = (User) session.getAttribute("user");

     OrderDAO dao = new OrderDAO();

     List<Order> orderList = dao.getOrdersByUser(user.getUserId());

     request.setAttribute("orders", orderList);

     RequestDispatcher rd = request.getRequestDispatcher("orders.jsp");

     rd.forward(request, response);
 }
}