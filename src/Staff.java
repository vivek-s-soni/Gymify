import java.time.LocalDate;

public class Staff {
    private int staffId;
    private int gid; // foreign key from admin
    private String name;
    private String email;
    private String phone;
    private String role;
    private Double salary;
    private LocalDate hireDate;
    private String shift;
    private String address;
    private String status;

    // Default constructor
    public Staff() {}

    // Getters and Setters
    public int getStaffId() {
        return staffId;
    }
    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public int getGid() {
        return gid;
    }
    public void setGid(int gid) {
        this.gid = gid;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    public Double getSalary() {
        return salary;
    }
    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }
    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public String getShift() {
        return shift;
    }
    public void setShift(String shift) {
        this.shift = shift;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    // toString()
    @Override
    public String toString() {
        return "\n========== STAFF DETAILS ==========\n" +
                "Staff ID    : " + staffId + "\n" +
                "Admin ID    : " + gid + "\n" +
                "Name        : " + name + "\n" +
                "Email       : " + email + "\n" +
                "Phone       : " + phone + "\n" +
                "Role        : " + role + "\n" +
                "Salary      : " + salary + "\n" +
                "Hire Date   : " + hireDate + "\n" +
                "Shift       : " + shift + "\n" +
                "Address     : " + address + "\n" +
                "Status      : " + status + "\n";
    }
}
