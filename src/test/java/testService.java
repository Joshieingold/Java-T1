import ITSD.Entity.Department;
import ITSD.Entity.Employee;
import ITSD.Entity.PayCategory;
import ITSD.Entity.Payroll;
import ITSD.Service.EmployeeService;
import ITSD.Service.EmployeeServiceException;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class testService {
    static Random random = new Random(System.nanoTime());

    @Test
    public void testDepartment() throws Exception {
        try (EmployeeService es = new EmployeeService()) {
            assert (!es.getDepartments().isEmpty());
            assert (es.getDepartment(1) != null);
            assert (es.getDepartment("1") != null);
        }
    }

    @Test
    public void testEmployee() throws Exception {
        try (EmployeeService es = new EmployeeService()) {
            var list = es.getEmployees();

            assert (!list.isEmpty());
            assert (es.getEmployee(list.getFirst().getId()) != null);
            assert (es.getEmployee(""+list.getFirst().getId()) != null);
        }
    }

    private void updateShouldFail(EmployeeService es, Employee e, boolean isAdmin, int ruleNumber, String message) {
        IO.println("Testing Rule " + ruleNumber + " - " + message);
        try {
            es.updateEmployee(e, isAdmin);
            fail("Exception NOT thrown");
        } catch (EmployeeServiceException ex) {
            String msg = ex.getMessage().toUpperCase();
            assertTrue(msg.contains("RULE") && msg.contains("" + ruleNumber),
                    "rule #" + ruleNumber + " not found:" + msg);
        } catch (Exception ex) {
            IO.println(ex.getMessage());
            fail("Wrong Exception thrown");
        }
    }

    @Test
    public void testEmployeeRule1() throws Exception {
        try (EmployeeService es = new EmployeeService()) {
            boolean isAdmin = false;

            IO.println("Employee w/o Payroll");
            Employee e = new Employee();
            updateShouldFail(es, e, isAdmin, 1, "name null");
            e.setName("");
            updateShouldFail(es, e, isAdmin, 1, "name empty");
            e.setName("name");

            updateShouldFail(es, e, isAdmin, 1, "code null");
            e.setCode("");
            updateShouldFail(es, e, isAdmin, 1, "code empty");
            e.setCode("9" + random.nextInt(999));

            updateShouldFail(es, e, isAdmin, 1, "dep null");
            e.setDepartment(new Department(1, ""));
            es.updateEmployee(e, isAdmin); // should succeed
            es.deleteEmployee(e);
        }
    }

    @Test
    public void testEmployeeRule2() throws Exception {
        try (EmployeeService es = new EmployeeService()) {
            boolean isAdmin = true;

            IO.println("Employee w/Payroll");
            Employee e = new Employee();
            e.setName("name");
            e.setCode("9" + random.nextInt(999));
            e.setDepartment(new Department(1, ""));

            Payroll p = new Payroll();
            p.setEmployee(e);
            e.setPayroll(p);
            updateShouldFail(es, e, isAdmin, 2, "no PayCategory");

            p.setCategory(PayCategory.Hourly);
            updateShouldFail(es, e, isAdmin, 2, "no Hourly");
            p.setHourlyRate(9.9);
            es.updateEmployee(e, isAdmin); // should succeed

            p.setCategory(PayCategory.Salary);
            updateShouldFail(es, e, isAdmin, 2, "no Salary");
            p.setAnnualSalary(19999);
            es.updateEmployee(e, isAdmin); // should succeed
            es.deleteEmployee(e);
        }
    }

// should NOT be needed, since Rule testing does delete
//    @Test
//    public void testEmployeeDelete() throws Exception {
//        try (EmployeeService es = new EmployeeService()) {
//            var list = es.getEmployees();
//            Employee e = list.getLast();
//            if (e != null) {
//                es.deleteEmployee(e);
//                assert (es.getEmployee(e.getId()) == null);
//                var list2 = es.getEmployees();
//                assert (list2.size() == list.size() - 1);
//            }
//        }
//    }

}