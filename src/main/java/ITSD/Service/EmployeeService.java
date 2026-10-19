package ITSD.Service;

import ITSD.Entity.*;
import ITSD.Repository.*;
import jakarta.servlet.http.HttpServletRequest;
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

    // NOTE: in order to have one common instance of this Service class for each
    // session.
    //  the attribute name HERE must match the id= used in the JSP useBean
    //
    static final String ATTR_NAME = "es";

    public static EmployeeService get(HttpServletRequest request) {
        EmployeeService service =
            (EmployeeService)request.getSession().getAttribute(ATTR_NAME);
        if (service == null) {
            service = new EmployeeService();
            System.out.println("new EmployeeService, SessionID=" +
                               request.getSession().getId());
            request.getSession().setAttribute(ATTR_NAME, service);
        }
        return service;
    }

    @Override
    public void close() throws Exception {
        try {
            departmentRepo.close();
        } catch (Exception _) {
        }
        try {
            employeeRepo.close();
        } catch (Exception _) {
        }
        try {
            payrollRepo.close();
        } catch (Exception _) {
        }
    }

    public boolean isAdmin(HttpServletRequest request) {
        Object o = request.getSession().getAttribute("isAdmin");
        if (o == null)
            return false;
        return (boolean)o;
    }

    public void setAdmin(HttpServletRequest request, boolean isAdmin) {
        request.getSession().setAttribute("isAdmin", isAdmin);
    }

    // return a list of all Departments
    public List<Department> getDepartments() { return departmentRepo.getAll(); }

    // return the department matching the supplied PK
    public Department getDepartment(String id) {
        List<Department> all = getDepartments();
        for (int i = 0; i < all.size(); i++) {
            Department current = all.get(i);
            if (current.getId() == Integer.parseInt(id)) {
                return current;
            }
        }
        return new Department();
    }

    // return the department matching the supplied PK
    public Department getDepartment(int id) {
        List<Department> all = getDepartments();
        for (int i = 0; i < all.size(); i++) {
            Department current = all.get(i);
            if (current.getId() == id) {
                return current;
            }
        }
        return new Department();
    }

    // return a list of all Employees
    public List<Employee> getEmployees() { return employeeRepo.getAll(); }

    // return the employee matching the supplied PK
    public Employee getEmployee(String id) {
        List<Employee> all = getEmployees();
        for (int i = 0; i < all.size(); i++) {
            Employee current = all.get(i);
            if (current.getId() == Integer.parseInt(id)) {
                return current;
            }
        }
        return new Employee();
    }

    // return the employee matching the supplied PK
    public Employee getEmployee(int id) {
        List<Employee> all = getEmployees();
        for (int i = 0; i < all.size(); i++) {
            Employee current = all.get(i);
            if (current.getId() == id) {
                return current;
            }
        }
        return new Employee();
    }

    // insert or update an employee
    public void updateEmployee(Employee e, boolean isAdmin) {

        // update() - Rule 1 - Name,Code & Department must be supplied
        //        throw new EmployeeServiceException("Rule 1: Name, Code &
        //        Department are required");
        // Rule 1:
        if (e.getDepartment() == null) {
            throw new EmployeeServiceException(
                "Rule 1: Name, Code & Department are required");
        }
        if (e.getCode().isEmpty() || e.getCode() == null) {
            throw new EmployeeServiceException(
                "Rule 1: Name, Code & Department are required");
        }
        if (e.getName() == null || e.getName().isEmpty()) {
            throw new EmployeeServiceException(
                "Rule 1: Name, Code & Department are required");
        }

        if (isAdmin) {
            if (e.getPayroll() == null) {
                throw new EmployeeServiceException(
                    "Rule 2: Invalid PayCategory");
            }
            if (e.getPayroll().getCategory() == PayCategory.Salary) {
                if (e.getPayroll().getAnnualSalary() <= 0) {
                    throw new EmployeeServiceException(
                        "Rule 2: Annual Salary is required");
                }
            } else if (e.getPayroll().getCategory() == PayCategory.Hourly) {
                if (e.getPayroll().getHourlyRate() <= 0) {
                    throw new EmployeeServiceException(
                        "Rule 2: Hourly Rate is required");
                }
            } else {
                throw new EmployeeServiceException(
                    "Rule 2: Invalid PayCategory");
            }
        }

        BetterUpdate(e);
    }
    private void BetterUpdate(Employee e) {
        if (e.getId() == 0) {
            employeeRepo.insert(e);
        } else {
            employeeRepo.update(e);
        }
    }

    // delete an employee
    public void deleteEmployee(Employee e) { employeeRepo.delete(e.getId()); }
}
