package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.model.Order;

public class OrderDAO {
	public boolean placeOrder(int userId){

	    boolean status = false;

	    try{

	        Connection con = DBConnection.getConnection();

	        String orderSql = "INSERT INTO orders(user_id,total_price,status) VALUES(?,?,?)";

	        PreparedStatement ps = con.prepareStatement(orderSql);

	        ps.setInt(1, userId);
	        ps.setInt(2, 2000);
	        ps.setString(3, "PLACED");

	        int rows = ps.executeUpdate();

	        if(rows > 0){

	            String deleteCart = "DELETE FROM cart WHERE user_id=?";

	            PreparedStatement ps2 = con.prepareStatement(deleteCart);

	            ps2.setInt(1, userId);

	            ps2.executeUpdate();

	            status = true;
	        }

	    }catch(Exception e){
	        e.printStackTrace();
	    }

	    return status;
	}
	
	public List<Order> getOrdersByUser(int userId){

	    List<Order> list = new ArrayList<>();

	    try{

	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM orders WHERE user_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, userId);

	        ResultSet rs = ps.executeQuery();

	        while(rs.next()){
	        	
	        	System.out.println(rs.getInt("order_id"));
	        	System.out.println(rs.getInt("user_id"));
	            Order order = new Order();
	            
	            order.setOrderId(rs.getInt("order_id"));
	            order.setUserId(rs.getInt("user_id"));
	            order.setTotalAmount(rs.getDouble("total_price"));
	            order.setOrderDate(rs.getTimestamp("order_date"));
	            order.setStatus(rs.getString("status"));

	            list.add(order);
	        }

	    }catch(Exception e){
	        e.printStackTrace();
	    }

	    return list;
	}
}
