package com.ecommerce.ecom_proj.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ecommerce.ecom_proj.model.Product;

public class ProductDB {
	Connection conn=null;
	public ProductDB() {
		try {
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5433/ecommerce","postgres","Aatish123@");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public void save(Product p) {
		String query="insert into product (name,brand) values (?,?)";
		try {
			PreparedStatement st= conn.prepareStatement(query);
			st.setString(1, p.getName());
			st.setString(2, p.getBrand());
			st.execute(); 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public List<Product> getAll(){	
		List<Product> products=new ArrayList<>();
		String query="select name,brand from product";
		try {
			PreparedStatement st= conn.prepareStatement(query);
			ResultSet rs= st.executeQuery();
			while(rs.next()) {
				Product p=new Product();
				p.setName(rs.getString(1));
				p.setBrand(rs.getString(2));
				products.add(p);
			}
			 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return products;
	}
}
