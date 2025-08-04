package test;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/customerlogin")
public class CustomerLoginServlet extends HttpServlet {

    // ✅ Handles GET requests: when user clicks the login link
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect("CustomerLogin.html");  // Make sure this file exists
    }

    // ✅ Handles POST requests: when user submits login form
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Get form data
        String mailid = req.getParameter("mailid");
        String pwd = req.getParameter("pwd");

        // Create bean and set values
        CustomerBean cb = new CustomerBean();
        cb.setMailid(mailid);
        cb.setPwd(pwd);

        // Validate customer login
        CustomerLoginDAO cld = new CustomerLoginDAO();
        CustomerBean result = cld.login(cb);

        if (result != null) {
            // Login successful, set session and redirect to customer home
            HttpSession ses = req.getSession();
            ses.setAttribute("cid", result.getId());
            ses.setAttribute("cname", result.getName());

            res.sendRedirect("CustomerHome.jsp");  // ✅ Create this page if not present
        } else {
            // Login failed
            req.setAttribute("msg", "Invalid Email or Password");
            RequestDispatcher rd = req.getRequestDispatcher("Msg.jsp");  // ✅ Ensure Msg.jsp exists
            rd.forward(req, res);
        }
    }
}
