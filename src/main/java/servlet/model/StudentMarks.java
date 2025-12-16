package servlet.model;


import java.util.Date;

public class StudentMarks {
    private int rollNo, subject1, subject2, subject3, subject4, total;
    private String name, email, address, description;
    private Date dob;

    public int getRollNo() { return rollNo; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }
    public int getSubject1() { return subject1; }
    public void setSubject1(int subject1) { this.subject1 = subject1; }
    public int getSubject2() { return subject2; }
    public void setSubject2(int subject2) { this.subject2 = subject2; }
    public int getSubject3() { return subject3; }
    public void setSubject3(int subject3) { this.subject3 = subject3; }
    public int getSubject4() { return subject4; }
    public void setSubject4(int subject4) { this.subject4 = subject4; }
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }
}