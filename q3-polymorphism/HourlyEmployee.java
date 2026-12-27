// Jethro Adjei-Anim 22484154 q3
public class HourlyEmployee extends Employee {

    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId); 
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double overtime = hoursWorked - 160;
        return 160 * hourlyRate + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}



