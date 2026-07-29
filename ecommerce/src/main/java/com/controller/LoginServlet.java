package com.controller;

import java.io.IOException;

import com.dao.UserDAO;
import com.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    
	private static final long serialVersionUID = -2273651142557161299L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();
        User user = dao.loginUser(email, password);

        if (user != null) {
        	HttpSession session = request.getSession();
        	session.setAttribute("user", user);
        	   if(user.getRole().equals("admin")){
        	        response.sendRedirect("dashboard.jsp");
        	    }else{
        	        response.sendRedirect("ProductServlet");
        	    }

        } else {

            // login failed
            response.sendRedirect("login.jsp?error=1");
        }
    }
}