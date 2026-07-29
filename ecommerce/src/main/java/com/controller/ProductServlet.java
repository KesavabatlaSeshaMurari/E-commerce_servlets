package com.controller;

import java.io.IOException;
import java.util.List;

import com.dao.ProductDAO;
import com.model.Product;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {

	private static final long serialVersionUID = -5626134303181292110L;

 protected void doGet(HttpServletRequest request, HttpServletResponse response)
         throws ServletException, IOException {

     HttpSession session = request.getSession(false);

     if(session == null || session.getAttribute("user") == null){
         response.sendRedirect("login.jsp");
         return;
     }

     User user = (User) session.getAttribute("user");

     ProductDAO dao = new ProductDAO();
     List<Product> products = dao.getAllProducts();

     request.setAttribute("products", products);

     if("admin".equals(user.getRole())){
         request.getRequestDispatcher("productsadmin.jsp").forward(request, response);
     }else{
         request.getRequestDispatcher("products.jsp").forward(request, response);
     }
 }
}