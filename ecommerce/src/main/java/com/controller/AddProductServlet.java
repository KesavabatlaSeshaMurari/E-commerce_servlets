package com.controller;

import java.io.IOException;

import com.dao.ProductDAO;
import com.model.Product;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet{


	private static final long serialVersionUID = -7320965526498174617L;

 protected void doPost(HttpServletRequest request,HttpServletResponse response)
         throws ServletException,IOException{

     String name = request.getParameter("name");
     String description = request.getParameter("description");
     double price = Double.parseDouble(request.getParameter("price"));
     int stock = Integer.parseInt(request.getParameter("stock"));
     String image = request.getParameter("image");
     int categoryId = Integer.parseInt(request.getParameter("categoryId"));

     Product product = new Product();

     product.setName(name);
     product.setDescription(description);
     product.setPrice(price);
     product.setStock(stock);
     product.setImage(image);
     product.setCategoryId(categoryId);

     ProductDAO dao = new ProductDAO();

     dao.addProduct(product);

     response.sendRedirect("ProductServlet");
 }
}