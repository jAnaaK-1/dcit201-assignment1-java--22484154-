// Jethro Adjei-Anim 22484154 q3
public class Employee {
    
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId){
        this.name = name;
        this.staffId = staffId;

    }
    
    public String getName(){
        return name;
    }

    public String staffId(){
        return staffId;
    }

    public double calculatePay(){
        return monthlySalary;

    }

    public String getRole(){
        return "Salaried";
    }


    @Override
    public String toString(){
        return "Staff ID: " + staffId + "|" + "Name: " + name + "|" + "Role: " + getRole() + "|" + "Salary: " + calculatePay();
    }


}
