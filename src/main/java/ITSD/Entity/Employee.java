package ITSD.Entity;

import ITSD.Repository.IEntityIntPK;
import jakarta.persistence.*;

// TODO 1.2 Employee Entity

@Entity
public class Employee implements IEntityIntPK {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Employee_id")
    int id;
    @Column(name = "Employee_code") String code;
    @Column(name = "Employee_name") String name;
    @JoinColumn(name = "Department_id") @ManyToOne Department department;

    @OneToOne(mappedBy = "employee", cascade = CascadeType.ALL,
              orphanRemoval = true)
    @JoinColumn(name = "Payroll_id")
    Payroll payroll;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        this.department = department;
    }

    public Payroll getPayroll() { return payroll; }
    public void setPayroll(Payroll payroll) { this.payroll = payroll; }

    @Override
    public String toString() {
        return "Employee{"
            + "name='" + name + '\'' + '}';
    }
}
