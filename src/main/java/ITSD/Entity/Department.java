package ITSD.Entity;

import ITSD.Repository.IEntityIntPK;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Department implements IEntityIntPK {
    @Id @Column(name = "Department_id") int id;
    @Column(name = "Department_name") String name;

    public Department() {}

    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    @Override
    public String toString() {
        return "Department{"
            + "name='" + name + '\'' + '}';
    }
}
