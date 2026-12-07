class Employee{
    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void newSalary(double amount){
        amount = (amount/100 * this.salary);
        salary = this.salary + amount;
        System.out.println("New salary of " + this.name + " is: " + salary);
    }
}



public class Employee_salary {
    public static void main(String[] args){
        //do something
        Employee emp = new Employee(1, "John Doe", 50000.0);
        emp.newSalary(20);
    }
}
