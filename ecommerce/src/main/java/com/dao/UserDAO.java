package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.model.User;

public class UserDAO {
	 private Connection connection;

	    public UserDAO() {
	        connection = DBConnection.getConnection();
	    }

	    // REGISTER USER
	    public boolean registerUser(User user) {

	        boolean status = false;

	        try {

	            String query = "INSERT INTO users(name,email,password,phone,address,role) VALUES(?,?,?,?,?,?)";

	            PreparedStatement ps = connection.prepareStatement(query);

	            ps.setString(1, user.getName());
	            ps.setString(2, user.getEmail());
	            ps.setString(3, user.getPassword());
	            ps.setString(4, user.getPhone());
	            ps.setString(5, user.getAddress());
	            ps.setString(6, user.getRole());

	            int rows = ps.executeUpdate();

	            if (rows > 0) {
	                status = true;
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return status;
	    }

	    // LOGIN USER
	    public User loginUser(String email, String password) {

	        User user = null;

	        try {

	            String query = "SELECT * FROM users WHERE email=? AND password=?";

	            PreparedStatement ps = connection.prepareStatement(query);

	            ps.setString(1, email);
	            ps.setString(2, password);

	            ResultSet rs = ps.executeQuery();

	            if (rs.next()) {

	                user = new User();

	                user.setUserId(rs.getInt("user_id"));
	                user.setName(rs.getString("name"));
	                user.setEmail(rs.getString("email"));
	                user.setRole(rs.getString("role"));
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return user;
	    }
}
