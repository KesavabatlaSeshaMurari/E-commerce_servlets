package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Product;

public class ProductDAO {
	public List<Product> getAllProducts() {

        List<Product> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while(rs.next()) {

                Product p = new Product();
                            
                p.setProductId(rs.getInt("product_id"));
                p.setName(rs.getString("name"));
                p.setDescription(rs.getString("description"));
                p.setPrice(rs.getDouble("price"));
                p.setStock(rs.getInt("stock"));
                p.setImage(rs.getString("image"));
                p.setCategoryId(rs.getInt("category_id"));

                list.add(p);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return list;
    }
	
	public boolean addProduct(Product product){

		 boolean status = false;

		 try{

		     Connection con = DBConnection.getConnection();

		     String sql="INSERT INTO products(name,description,price,stock,image,category_id) VALUES(?,?,?,?,?,?)";

		     PreparedStatement ps=con.prepareStatement(sql);

		     ps.setString(1,product.getName());
		     ps.setString(2,product.getDescription());
		     ps.setDouble(3,product.getPrice());
		     ps.setInt(4,product.getStock());
		     ps.setString(5,product.getImage());
		     ps.setInt(6,product.getCategoryId());

		     int rows=ps.executeUpdate();

		     if(rows>0){
		         status=true;
		     }

		 }catch(Exception e){
		     e.printStackTrace();
		 }

		 return status;
		}
	
	public boolean deleteProduct(int productId){

	    boolean status = false;

	    try{

	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM products WHERE product_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, productId);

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
