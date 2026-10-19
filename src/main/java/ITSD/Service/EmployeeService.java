package ITSD.Service;

import ITSD.Entity.*;
import ITSD.Repository.*;
import jakarta.servlet.http.HttpServletRequest;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService implements AutoCloseable {
    IRepository<Department> departmentRepo;
    IRepository<Employee> employeeRepo;
    IRepository<Payroll> payrollRepo;

    public EmployeeService() {
        departmentRepo = new RepositoryIntPK<>(Department.class);
        employeeRepo = new RepositoryIntPK<>(Employee.class);
        payrollRepo = new RepositoryIntPK<>(Payroll.class);
    }

    //NOTE: in order to have one common instance of this Service class for each session.
    // the attribute name HERE must match the id= used in the JSP useBean
    //
    static final String ATTR_NAME = "es";

    public static EmployeeService get(HttpServletRequest request) {
        EmployeeService service = (EmployeeService) request.getSession().getAttribute(ATTR_NAME);
        if (service == null) {
            service = new EmployeeService();
            System.out.println("new EmployeeService, SessionID=" + request.getSession().getId());
            request.getSession().setAttribute(ATTR_NAME, service);
        }
        return service;
    }

    @Override
    public void close() throws Exception {
        try { departmentRepo.close(); } catch (Exception _) { }
        try { employeeRepo.close(); } catch (Exception _) { }
        try { payrollRepo.close(); } catch (Exception _) { }
    }

    public boolean isAdmin(HttpServletRequest request) {
        Object o = request.getSession().getAttribute("isAdmin");
        if (o == null)
            return false;
        return (boolean) o;
    }

    public void setAdmin(HttpServletRequest request, boolean isAdmin) {
        request.getSession().setAttribute("isAdmin", isAdmin);
    }

    // return a list of all Departments
    public List<Department> getDepartments() {
        // TODO 2.1 getDepartments()
        return new ArrayList<>();
    }

    // return the department matching the supplied PK
    public Department getDepartment(String id) {
        // TODO 2.2 getDepartment(id)
        return new Department();
    }

    // return the department matching the supplied PK
    public Department getDepartment(int id) {
        // TODO 2.2 getDepartment()
        return new Department();
    }

    // return a list of all Employees
    public List<Employee> getEmployees() {
        // TODO 2.3 getEmployees()
        return new ArrayList<>();
    }

    // return the employee matching the supplied PK
    public Employee getEmployee(String id) {
        // TODO 2.4 getEmployee(id)
        return new Employee();
    }

    // return the employee matching the supplied PK
    public Employee getEmployee(int id) {
        // TODO 2.4 getEmployee(id)
        return new Employee();
    }

    // insert or update an employee
    public void updateEmployee(Employee e, boolean isAdmin) {

        // TODO 2.4 update() - Rule 1 - Name,Code & Department must be supplied
//        throw new EmployeeServiceException("Rule 1: Name, Code & Department are required");

        // TODO 2.5 update() - Rule 2 - pay must not be zero
//        if (isAdmin) {
//            throw new EmployeeServiceException("Rule 2: Hourly Rate is required");
//            throw new EmployeeServiceException("Rule 2: Annual Salary is required");
//            throw new EmployeeServiceException("Rule 2: Invalid PayCategory");
//        }

        // TODO 2.6 update() - do database insert or update
    }

    // delete an employee
    public void deleteEmployee(Employee e) {
        // TODO 2.7 delete() - do database delete
    }

}
