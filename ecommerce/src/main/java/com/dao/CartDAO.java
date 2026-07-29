package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Cart;

public class CartDAO {
	public boolean addToCart(Cart cart) {

	     boolean status = false;

	     try {

	         Connection con = DBConnection.getConnection();

	         String sql = "INSERT INTO cart(user_id,product_id,quantity) VALUES(?,?,?)";

	         PreparedStatement ps = con.prepareStatement(sql);

	         ps.setInt(1, cart.getUserId());
	         ps.setInt(2, cart.getProductId());
	         ps.setInt(3, cart.getQuantity());

	         int rows = ps.executeUpdate();

	         if(rows > 0) {
	             status = true;
	         }

	     } catch(Exception e) {
	         e.printStackTrace();
	     }

	     return status;
	 }
	
	public List<Cart> getCartByUser(int userId){

	    List<Cart> list = new ArrayList<>();

	    try{

	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT c.cart_id, p.name, p.price, c.quantity, p.image " +
	                     "FROM cart c JOIN products p ON c.product_id = p.product_id " +
	                     "WHERE c.user_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, userId);

	        ResultSet rs = ps.executeQuery();

	        while(rs.next()){

	            Cart cart = new Cart();

	            cart.setCartId(rs.getInt("cart_id"));
	            cart.setProductName(rs.getString("name"));
	            cart.setPrice(rs.getDouble("price"));
	            cart.setQuantity(rs.getInt("quantity"));
	            cart.setImage(rs.getString("image"));

	            list.add(cart);
	        }

	    }catch(Exception e){
	        e.printStackTrace();
	    }

	    return list;
	}
	
	public boolean deleteCartItem(int cartId){

	    boolean status = false;

	    try{

	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM cart WHERE cart_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, cartId);

	        int rows = ps.executeUpdate();

	        if(rows > 0){
	            status = true;
	        }

	    }catch(Exception e){
	        e.printStackTrace();
	    }

	    return status;
	}
}
