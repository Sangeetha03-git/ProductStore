package test;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/CustomerLogout")  // 'c' for customer
public class CustomerLogout extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession hs = req.getSession(false);
        if (hs == null) {
            req.setAttribute("msg", "Session Expired...<br>");
            req.getRequestDispatcher("Msg.jsp").forward(req, res);
        } else {
            hs.removeAttribute("cbean");  // remove customer bean
            hs.removeAttribute("alist");  // if product list exists
            req.setAttribute("msg", "Customer LoggedOut Successfully...<br>");
            req.getRequestDispatcher("CustomerLogout.jsp").forward(req, res);
        }
    }
}
