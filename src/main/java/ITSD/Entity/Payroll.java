package ITSD.Entity;

import ITSD.Repository.IEntityIntPK;
import jakarta.persistence.*;

@Entity
public class Payroll implements IEntityIntPK {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Payroll_id")
    int id;

    @JoinColumn(name = "Employee_id")
    @OneToOne(fetch = FetchType.LAZY)
    Employee employee;

    @Column(name = "PayCategory_id")
    @Enumerated(EnumType.ORDINAL)
    PayCategory category;

    @Column(name = "Hourly_Rate") double hourlyRate;
    @Column(name = "Annual_Salary") double annualSalary;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }

    public PayCategory getCategory() { return category; }
    public void setCategory(PayCategory category) { this.category = category; }

    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) {
        this.hourlyRate = hourlyRate;
    }

    public double getAnnualSalary() { return annualSalary; }
    public void setAnnualSalary(double annualSalary) {
        this.annualSalary = annualSalary;
    }

    @Override
    public String toString() {
        return "Payroll{"
            + "employee=" + employee + ", category=" + category + '}';
    }
}
