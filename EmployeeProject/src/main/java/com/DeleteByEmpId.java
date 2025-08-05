package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;

@WebServlet("/DeleteByEmpId")
public class DeleteByEmpId extends GenericServlet {

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		String EmployeeId = req.getParameter("empid");

		PrintWriter out = res.getWriter();

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db", "root", "1234");

			PreparedStatement ps = c.prepareStatement("delete from employees where empid=?");

			ps.setString(1, EmployeeId);

			ps.executeUpdate();

			c.close();

			out.print("<h1>Data Deleted</h1>");

		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}

	}
}


