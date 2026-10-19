package ITSD.Controller;

import ITSD.Entity.*;
import ITSD.Service.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import jdk.jfr.Category;

@WebServlet(value = "/Employee/Edit")
public class EmployeeEditServlet extends HttpServlet {
    EmployeeService es;

    @Override
    public void destroy() {
        try {
            if (es != null)
                es.close();
        } catch (Exception _) {
        }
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
        String id = request.getParameter("id");
        if (id == null || id.isEmpty()) {
            // do nothing :) lazy code
            // should be inverted
            // dk what to do with this error.
        } else {
            e = es.getEmployee(id);
        }
        request.setAttribute("error", error);
        request.setAttribute("e", e);
        request.setAttribute("departmentList", es.getDepartments());
        request.getRequestDispatcher("/EmployeeEdit.jsp")
            .forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
        throws IOException, ServletException {

        Employee e = null;
        String id = request.getParameter("id");
        String error = null;
        boolean isAdmin = es.isAdmin(request);
        e = es.getEmployee(id);
        try {
            if (es == null)
                es = EmployeeService.get(request);

            // TODO 3.2 doPost() - retrieve record from DB
            // when user is Adding an Employee, the "id" parameter will be "0"

            if (error == null) {
                if (!"delete".equalsIgnoreCase(
                        request.getParameter("action"))) {
                    Department d =
                        es.getDepartment(request.getParameter("departmentID"));
                    String employeeName = request.getParameter("name");
                    String code = request.getParameter("code");

                    e.setName(employeeName);
                    e.setCode(code);
                    e.setDepartment(d);

                    // TODO 3.3 - update employee from FORM parameters (reg
                    // mode)
                    if (isAdmin) {
                        String category = request.getParameter("categoryID");
                        PayCategory pc = PayCategory.valueOf(category);
                        Payroll pr = new Payroll();
                        pr.setEmployee(e);
                        pr.setCategory(pc);
                        if (pc == PayCategory.Hourly) {
                            String money = request.getParameter("hourly");
                            if (money == null || money.isEmpty()) {

                                // DO NOTHING ?
                            } else {
                                pr.setHourlyRate(Double.parseDouble(money));
                            }
                        } else if (pc == PayCategory.Salary) {
                            String money = request.getParameter("salary");
                            if (money == null || money.isEmpty()) {

                                // DO NOTHING?
                            } else {
                                pr.setAnnualSalary(Double.parseDouble(money));
                            }
                        }
                        e.setPayroll(pr);
                    }
                    // then do database update
                    es.updateEmployee(e, isAdmin);

                } else {
                    es.deleteEmployee(e);
                }
                response.sendRedirect(request.getContextPath() + ("/Employee/"
                                                                  + "List"));
            }
        } catch (EmployeeServiceException ex) {
            error = ex.getMessage();
            request.setAttribute("error", error);
            request.setAttribute("e", e);
            request.setAttribute("departmentList", es.getDepartments());
            request.getRequestDispatcher("/EmployeeEdit.jsp")
                .forward(request, response);
        } catch (Exception exx) {

            error = exx.getMessage();
            request.setAttribute("error", error);
            request.setAttribute("e", e);
            request.setAttribute("departmentList", es.getDepartments());
            request.getRequestDispatcher("/EmployeeEdit.jsp")
                .forward(request, response);
        }
    }
}
