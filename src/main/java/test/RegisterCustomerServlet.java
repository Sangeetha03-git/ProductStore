package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/register")
public class RegisterCustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String city = request.getParameter("city");
        String mailid = request.getParameter("mailid");
        String phno = request.getParameter("phno");
        String pwd = request.getParameter("pwd");

        Connection con = null;
        PreparedStatement ps = null;

        try {
            // ✅ Get connection from your utility
            con = DBConnection.getCon();

            String query = "INSERT INTO CUSTOMER70 (ID, NAME, CITY, MAILID, PHNO, PWD) " +
                           "VALUES (CUSTOMER_SEQ.NEXTVAL, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, city);
            ps.setString(3, mailid);
            ps.setString(4, phno);
            ps.setString(5, pwd);

            int i = ps.executeUpdate();

            out.println("<html><body>");
            if (i > 0) {
                out.println("<h3 style='color: green;'>Registration Successful!</h3>");
                // ✅ always point to your login servlet (not html file)
                out.println("<p><a href='CustomerLogin.html'>Click here to Login</a></p>");
            } else {
                out.println("<h3 style='color: red;'>Registration Failed. Please try again.</h3>");
            }
            out.println("</body></html>");

        } catch (SQLException e) {
            out.println("<html><body>");
            if (e.getErrorCode() == 1017) {
                out.println("<h3 style='color: red;'>Database login failed (ORA-01017): Invalid username/password</h3>");
            } else {
                out.println("<h3 style='color: red;'>SQL Error: " + e.getMessage() + "</h3>");
            }
            out.println("</body></html>");
        } catch (Exception e) {
            out.println("<html><body><h3 style='color:red;'>Error: " + e.getMessage() + "</h3></body></html>");
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            // ❗ Do not close shared connection
        }
    }
}
