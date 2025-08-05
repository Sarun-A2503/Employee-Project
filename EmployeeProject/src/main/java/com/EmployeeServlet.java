package com;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    private static final String DB_URL = "jdbc:mysql://localhost:3306/employee_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "1234";

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
            throws ServletException, IOException {

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        String action = req.getParameter("action"); // Check which button was pressed

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {

                if ("register".equalsIgnoreCase(action)) {
                    // Registration Logic
                    PreparedStatement ps = conn.prepareStatement(
                        "INSERT INTO employees VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)");
                    ps.setString(1, req.getParameter("empid"));
                    ps.setString(2, req.getParameter("password")); // Store password
                    ps.setString(3, req.getParameter("empName"));
                    ps.setString(4, req.getParameter("gender"));
                    ps.setString(5, req.getParameter("dob"));
                    ps.setString(6, req.getParameter("email"));
                    ps.setLong(7, Long.parseLong(req.getParameter("contact")));
                    ps.setString(8, req.getParameter("address"));
                    ps.setString(9, req.getParameter("department"));
                    ps.setString(10, req.getParameter("designation"));
                    ps.setString(11, req.getParameter("doj"));
                    ps.setString(12, req.getParameter("employmentType"));
                    ps.setString(13, req.getParameter("salary"));

                    int rows = ps.executeUpdate();
                    out.println(rows > 0 ? "<h3>Employee Registered Successfully</h3>" 
                                         : "<h3>Registration Failed</h3>");
                }
                else if ("login".equalsIgnoreCase(action)) {
                    // Login Logic
                    PreparedStatement ps = conn.prepareStatement(
                        "SELECT * FROM employees WHERE empid=? AND password=?");
                    ps.setString(1, req.getParameter("empid"));
                    ps.setString(2, req.getParameter("password"));

                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                    	out.println("<html><head><title>Employee Details</title>");
        				out.println("<style>");
        				out.println("body { font-family: Arial; background-color: #f0f8ff; padding: 20px; }");
        				out.println(".container { background: #fff; border-radius: 10px; padding: 20px; max-width: 500px; margin: auto; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        				out.println("h2 { color: #333; }");
        				out.println("p { line-height: 1.6; }");
        				out.println("strong { color: #555; }");
        				out.println("</style>");
        				out.println("</head><body>");
        				out.println("<div class='container'>");
        				out.println("<h2>Welcome, " + rs.getString("empName") + "!</h2>");
        				out.println("<p><strong>Gender:</strong> " + rs.getString("gender") + "</p>");
        				out.println("<p><strong>DOB:</strong> " + rs.getString("dob") + "</p>");
        				out.println("<p><strong>Email:</strong> " + rs.getString("email") + "</p>");
        				out.println("<p><strong>Contact:</strong> " + rs.getString("contact") + "</p>");
        				out.println("<p><strong>Address:</strong> " + rs.getString("address") + "</p>");
        				out.println("<p><strong>Department:</strong> " + rs.getString("department") + "</p>");
        				out.println("<p><strong>Designation:</strong> " + rs.getString("designation") + "</p>");
        				out.println("<p><strong>DOJ:</strong> " + rs.getString("doj") + "</p>");
        				out.println("<p><strong>Employment Type:</strong> " + rs.getString("employmentType") + "</p>");
        				out.println("<p><strong>Salary:</strong> " + rs.getString("salary") + "</p>");
        				out.println("</div></body></html>");
                    } else {
                        out.println("<h3>Invalid Employee ID or Password</h3>");
                       
                    }
                } 
                else {
                    out.println("<h3>Invalid Action</h3>");
                }

            }
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace();
        }
    }
}

