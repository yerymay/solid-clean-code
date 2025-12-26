package openclose;

public class EmployeePartTime extends Employee {
    public EmployeePartTime(String fullname, int hoursWorked) {
        super(fullname, hoursWorked);
    }

    @Override
    public double calculateSalary() {
       double hourValue = 20000;
       double salary = hourValue * getHoursWorked();

       if (getHoursWorked() > 160) {
            double effortCompensation = 5000;
            int extraDays = getHoursWorked() - 160;
            salary += effortCompensation * extraDays;
        }
        return salary;
    }
}
