package openclose;

public class EmployeeFullTime extends Employee{
    public EmployeeFullTime(String fullname, int hoursWorked) {
        super(fullname, hoursWorked);
    }

    @Override
    public double calculateSalary() {
        double hourValue = 30000;
        return hourValue * getHoursWorked();
    }
}
