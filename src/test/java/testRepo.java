import ITSD.Entity.Department;
import ITSD.Entity.Employee;
import ITSD.Entity.PayCategory;
import ITSD.Entity.Payroll;
import ITSD.Repository.IRepository;
import ITSD.Repository.RepositoryIntPK;
import org.junit.jupiter.api.Test;

public class testRepo {

    @Test
    public void testDepartmentRepo() throws Exception {
        try (IRepository<Department> repo = new RepositoryIntPK<>(Department.class)) {
            IO.println("*** testDepartmentRepo");
            var list = repo.getAll();
            assert(list.size() > 1);
        }
    }

    @Test
    public void testEmployeeRepo() throws Exception {
        try (IRepository<Employee> repo = new RepositoryIntPK<>(Employee.class)) {
            IO.println("*** testEmployeeRepo");
            var list = repo.getAll();
            assert(list.size() > 1);
        }
    }

    @Test
    public void testPayrollRepo() throws Exception {
        try (IRepository<Payroll> repo = new RepositoryIntPK<>(Payroll.class)) {
            IO.println("*** testPayrollRepo");
            var list = repo.getAll();
            assert(list.size() > 1);
        }
    }

    @Test
    public void testEmployeeInsert() throws Exception {
        try (IRepository<Employee> repo = new RepositoryIntPK<>(Employee.class)) {
            IO.println("*** testEmployeeInsert");
            var list = repo.getAll();
            for (Employee e : list)
                if (e.getCode().startsWith("9"))
                    repo.delete(e);

            IO.println("Employee w/o Payroll");
            Employee e1 = new Employee();
            e1.setDepartment(new Department(1, ""));
            e1.setName("Employee w/o Payroll");
            e1.setCode("901");
            repo.insert(e1);
            assert(e1.getId() > 0);

            IO.println("Add Payroll to existing Employee");
            Payroll p1 = new Payroll();
            p1.setEmployee(e1);
            e1.setPayroll(p1);
            p1.setCategory(PayCategory.Hourly);
            p1.setHourlyRate(9.9);
            repo.update(e1);

            IO.println("Employee w/o Payroll");
            Employee e2 = new Employee();
            e2.setDepartment(new Department(1, ""));
            e2.setName("Employee w/o Payroll");
            e2.setCode("902");
            Payroll p2 = new Payroll();
            p2.setEmployee(e2);
            p2.setCategory(PayCategory.Hourly);
            p2.setHourlyRate(9.9);
            e2.setPayroll(p2);
            repo.insert(e2);
            assert(e2.getId() > 0);
            assert(e2.getPayroll().getId() > 0);
        }
    }
}
