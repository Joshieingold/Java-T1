package ITSD.Controller;

import ITSD.Entity.*;
import ITSD.Service.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet(value = "/Employee/Edit")
public class EmployeeEditServlet extends HttpServlet {
    EmployeeService es;

    @Override
    public void destroy() {
        try { if (es != null) es.close(); }
        catch (Exception _) { }
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        if (es == null)
            es = EmployeeService.get(request);
        boolean isAdmin = es.isAdmin(request);

        String error = null;
        Employee e = new Employee();

        // TODO 3.1 complete doGet()
        // when user is Adding an Employee, the "id" parameter will be missing

        request.setAttribute("error", error);
        request.setAttribute("e", e);
        request.setAttribute("departmentList", es.getDepartments());
        request.getRequestDispatcher("/EmployeeEdit.jsp")
                .forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {

        if (es == null)
            es = EmployeeService.get(request);
        boolean isAdmin = es.isAdmin(request);

        String error = null;
        Employee e = null;

        // TODO 3.2 doPost() - retrieve record from DB
        // when user is Adding an Employee, the "id" parameter will be "0"

        if (error == null) {
            if (!"delete".equalsIgnoreCase(request.getParameter("action"))) {

                // TODO 3.3 - update employee from FORM parameters (reg mode)
                if (isAdmin) {
                    // TODO 3.4 - update payroll from FORM parameters (admin mode)
                }

                // then do database update

            } else {
                // TODO 3.5 - delete the employee

            }
        }

        if (error != null) {
            // on error, return to Edit page (Server-Side forward)
            request.setAttribute("error", error);
            request.setAttribute("e", e);
            request.setAttribute("departmentList", es.getDepartments());
            request.getRequestDispatcher("/EmployeeEdit.jsp")
                    .forward(request, response);
        }
        else
            // on success, return to List page (Client-Side redirect)
            response.sendRedirect(request.getContextPath() + "/Employee/List");
    }

}