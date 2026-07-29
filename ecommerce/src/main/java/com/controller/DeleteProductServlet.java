package com.controller;

import java.io.IOException;

import com.dao.ProductDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/delete-product")
public class DeleteProductServlet extends HttpServlet{

	private static final long serialVersionUID = -8622752637522300192L;

 protected void doGet(HttpServletRequest request,HttpServletResponse response)
         throws ServletException,IOException{

     int id=Integer.parseInt(request.getParameter("id"));

     ProductDAO dao=new ProductDAO();

     dao.deleteProduct(id);

     response.sendRedirect("ProductServlet");
 }
}
