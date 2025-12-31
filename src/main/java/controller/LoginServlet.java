package controller;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import dao.DBUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException, ServletException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        System.out.println(user + pass);
        try {
            Connection con = DBUtil.getConnection();
            PreparedStatement ps =
                con.prepareStatement("SELECT role FROM users WHERE username=? AND password=?");

            ps.setString(1, user);
            ps.setString(2, pass);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String role = rs.getString("role");
                if ("STAFF".equals(role)) {
                    res.sendRedirect("staff_dashboard.jsp");
                } else {
                    res.sendRedirect("student_profile.jsp");
                }
            } else {
                res.getWriter().println("Invalid Login");
            }
        } catch (Exception e) {
            e.printStackTrace();
            res.getWriter().println("Server Error");
        }
    }
}