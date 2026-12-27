//Jethro Adjei-Anim - 22484154 - q3
public class Intern extends Employee {
    private static final double STIPEND = 1200;
    

    public Intern(String name, String staffId, final double STIPEND) {
        super(name, staffId);

    


    }

    @Override
    public String getRole() {
        return "Intern";
    }
}