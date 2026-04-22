package com.reposistory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.entity.Customer;

public class CustomerReposisitory {
	public void inserRecord(Customer c) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Customer_info", "root", "Payal24May");
		PreparedStatement ps = con
				.prepareStatement("insert into Customer(id,name,product_id,address,mobNo)values(?,?,?,?,?)");
		ps.setInt(1, c.getId());
		ps.setString(2, c.getName());
		ps.setInt(3, c.getProduct_id());
		ps.setString(4, c.getAddress());
		ps.setLong(5, c.getMobNo());

		int a = ps.executeUpdate();
		if (a > 0) {
			System.out.println("Data is inserted");

		} else {
			System.out.println("Data is not inserted");
		}

		con.close();
	}

	public void searchById(int s) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Customer_info", "root", "Payal24May");
		PreparedStatement ps = con.prepareStatement("Select * from Customer where id = ?");
		ps.setInt(1, s);

		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getString("product_id" + " ")
					+ rs.getString("address") + " " + rs.getLong("mobNo"));
		}

		con.close();
	}

	public void getAllRecords(Customer c) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Customer_info", "root", "Payal24May");
		PreparedStatement ps = con.prepareStatement("Select * from Customer ");

		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getString("product_id") + " "
					+ rs.getString("address") + " " + rs.getLong("mobNo"));
		}

		con.close();
	}

	public void deleteRecord(int id) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Customer_info", "root", "Payal24May");
		PreparedStatement ps = con.prepareStatement("delete from Customer where id=?");
		ps.setInt(1, id);
		int n = ps.executeUpdate();
		if (n > 0) {
			System.out.println("Data is deleted");

		} else {
			System.out.println("Data is not deleted");
		}

	}

	public void updateRecord(Customer cu) throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Customer_info", "root", "Payal24May");
		PreparedStatement ps = con.prepareStatement("update customer set name =? where id=?");
		ps.setString(1, cu.getName());
		ps.setInt(2, cu.getId());
		

		int n = ps.executeUpdate();
		if (n > 0) {
			System.out.println("Data is update");

		} else {
			System.out.println("Data is not updated");
		}

	}
}