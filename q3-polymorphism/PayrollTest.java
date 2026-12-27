//Jethro Adjei-Anim - 22484154 - q3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "S001"),
            new HourlyEmployee("Kofi Boateng", "H002", 20, 175),
            new CommissionEmployee("Esi Owusu", "C003", 2000, 50000, 0.05),
            new Intern("Yaw Darko", "I004", 1200 )
        };

        
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));


        Employee one = staff[1];
        System.out.printf("%nBonus for %s (10%%): GHS %.2f%n",
                one.getName(), Payroll.calculateBonus(one));
        System.out.printf("Bonus for %s (15%%): GHS %.2f%n%n",
                one.getName(), Payroll.calculateBonus(one, 15));

    
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}