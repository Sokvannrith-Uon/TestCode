package RIH_Developer;
class Employees {
    private final double salary=150;
    double calculatorSalary() {
        return salary;
    }
    public double setSalary(){
        return salary;
    }
    void employeeDisplay() {
        System.out.println("This is the emp :" +setSalary());
    }
    void teacherSalary(){
        System.out.println("Salary emp:" + calculatorSalary());
    }
}
class Teachers extends Employees {
    double hoursRate;
    double hours;
    Teachers(double hoursRate, double hours) {
        this.hours = hours;
        this.hoursRate = hoursRate;
    }
    @Override
    double calculatorSalary() {
        return hoursRate * hours;
    }
}
public class Practice {
    public static void main(String[] args) {
        Employees employee = new Employees();
        Employees employees = new Teachers(3,3);
        employee.employeeDisplay();
        employees.teacherSalary();
    }
}
