package com.model;

import java.sql.Timestamp;

public class Order {
	 private int orderId;
	    private int userId;
	    private double totalPrice;
	    private Timestamp orderDate;
	    private String status;
	    private double TotalAmount;

	    public Order(int orderId, int userId, double totalPrice, Timestamp orderDate, String status,
				double TotalAmount) {
			super();
			this.orderId = orderId;
			this.userId = userId;
			this.totalPrice = totalPrice;
			this.orderDate = orderDate;
			this.status = status;
			this.TotalAmount = TotalAmount;
		}

		public double getTotalAmount() {
			return TotalAmount;
		}

		public void setTotalAmount(double TotalAmount) {
			this.TotalAmount = TotalAmount;
		}

		public Order() {}

	    public Order(int orderId, int userId, double totalPrice,
	                 Timestamp orderDate, String status) {
	        this.orderId = orderId;
	        this.userId = userId;
	        this.totalPrice = totalPrice;
	        this.orderDate = orderDate;
	        this.status = status;
	    }

	    public int getOrderId() {
	        return orderId;
	    }

	    public void setOrderId(int orderId) {
	        this.orderId = orderId;
	    }

	    public int getUserId() {
	        return userId;
	    }

	    public void setUserId(int userId) {
	        this.userId = userId;
	    }

	    public double getTotalPrice() {
	        return totalPrice;
	    }

	    public void setTotalPrice(double totalPrice) {
	        this.totalPrice = totalPrice;
	    }

	    public Timestamp getOrderDate() {
	        return orderDate;
	    }

	    public void setOrderDate(Timestamp orderDate) {
	        this.orderDate = orderDate;
	    }

	    public String getStatus() {
	        return status;
	    }

	    public void setStatus(String status) {
	        this.status = status;
	    }

}
