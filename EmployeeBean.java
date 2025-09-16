import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class EmployeeBean implements Serializable {
    private String employeeId;
    private String firstName;
    private String lastName;
    private double salary;
    private String department;
    private Date hireDate;
    private boolean active;

    public EmployeeBean() {}
    public EmployeeBean(String id, String f, String l, double s, String dept, Date date, boolean a) {
        this.employeeId = id; this.firstName = f; this.lastName = l;
        this.salary = s; this.department = dept; this.hireDate = date; this.active = a;
    }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String id) { this.employeeId = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String name) { this.firstName = name; }
    public String getLastName() { return lastName; }
    public void setLastName(String name) { this.lastName = name; }
    public double getSalary() { return salary; }
    public void setSalary(double s) { if (s > 0) this.salary = s; }
    public String getDepartment() { return department; }
    public void setDepartment(String dept) { this.department = dept; }
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date d) { this.hireDate = d; }
    public boolean isActive() { return active; }
    public void setActive(boolean a) { this.active = a; }

    public String getFullName() { return firstName+" "+lastName; }

    @Override
    public String toString() { return getFullName()+" ("+employeeId+") - "+department; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EmployeeBean)) return false;
        EmployeeBean e = (EmployeeBean) o;
        return Objects.equals(employeeId,e.employeeId);
    }
    @Override
    public int hashCode() { return Objects.hash(employeeId); }
}