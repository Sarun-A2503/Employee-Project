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

@WebServlet("/Update")
public class Update extends GenericServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
        long contact = Long.parseLong(req.getParameter("contact"));
        String address = req.getParameter("address");
        String empId = req.getParameter("empid");
        String employmentType = req.getParameter("employmentType");

        PrintWriter out = res.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db", "root", "1234");

            PreparedStatement ps = c.prepareStatement(
                "UPDATE employees SET contact=?, address=? WHERE empid=? AND employmentType=?");

            ps.setLong(1, contact);
            ps.setString(2, address);
            ps.setString(3, empId);
            ps.setString(4, employmentType);

            int rowsUpdated = ps.executeUpdate();

            c.close();

            if (rowsUpdated > 0) {
                out.print("<h1>Data Updated Successfully</h1>");
            } else {
                out.print("<h1>No Matching Record Found</h1>");
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }
}
