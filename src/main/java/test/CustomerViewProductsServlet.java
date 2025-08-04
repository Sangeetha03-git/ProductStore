package test;

import java.io.*;
import java.util.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/viewProducts")
public class CustomerViewProductsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession hs = req.getSession(false);
        if (hs == null) {
            req.setAttribute("msg", "Session Expired...<br>");
            req.getRequestDispatcher("Msg.jsp").forward(req, res);
        } else {
            ArrayList<ProductBean> al = new ViewAllProductsDAO().retrive();

            // DEBUG
            System.out.println("Products retrieved: " + (al != null ? al.size() : "null list"));

            hs.setAttribute("alist", al);
            req.getRequestDispatcher("CustomerViewProducts.jsp").forward(req, res);
        }
    }
}
