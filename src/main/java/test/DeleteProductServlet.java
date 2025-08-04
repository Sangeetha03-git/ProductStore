package test;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@SuppressWarnings("serial")
@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String pCode = req.getParameter("pcode");
        int k = new DeleteProductDAO().delete(pCode);

        if (k > 0) {
            // Deletion successful – redirect to the product list page
            res.sendRedirect("view");  // "view" should be the servlet URL that loads product list
        } else {
            // Deletion failed – show message
            req.setAttribute("msg", "Product Deletion Failed");
            RequestDispatcher rd = req.getRequestDispatcher("Msg.jsp");
            rd.forward(req, res);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        doPost(req, res);
    }
}
