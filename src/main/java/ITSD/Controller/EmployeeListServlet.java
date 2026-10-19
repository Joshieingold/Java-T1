package ITSD.Controller;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import ITSD.Entity.*;
import ITSD.Service.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(value = "/Employee/List")
public class EmployeeListServlet extends HttpServlet {
    EmployeeService es;

    @Override
    public void destroy() {
        try { es.close(); }
        catch (Exception _) { }
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        if (es == null)
            es = EmployeeService.get(request);

        // EmployeeList gets the "Admin flag" fom index.jsp
        // rather than ENDLESSLY pass this parameter from request-to-request
        // we will store it ONCE, in our SESSION Attribute Collection
        // "isAdmin" is then easily available in both Servlet & JSP code
        //
        boolean isAdmin;
        String p = request.getParameter("admin");
        if (p != null)
            es.setAdmin(request, isAdmin = "1".equals(p));
        else
            isAdmin = es.isAdmin(request);

        request.setAttribute("list", es.getEmployees());
        request.getRequestDispatcher("/EmployeeList.jsp")
                .forward(request, response);
    }
}