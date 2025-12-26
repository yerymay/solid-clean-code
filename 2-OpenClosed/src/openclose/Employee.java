package openclose;

public abstract class Employee {
    protected String fullname;
    protected int hoursWorked;

    public Employee(String fullname, int hoursWorked) {
        this.fullname = fullname;
        this.hoursWorked = hoursWorked;
    }

    public String getFullname() {
        return fullname;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public abstract double calculateSalary();
}