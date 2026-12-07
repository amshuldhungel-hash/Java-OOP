public class Staticekeyword{
    public static void main(String[] args){
        Student s1 = new Student("John", 20, 101);
        Student s2 = new Student("Alice", 21, 102);

        //Student.college = "ABC University";

        System.out.println("Student 1: " + s1.name + ", Age: " + s1.age + ", Roll Number: " + s1.rollNumber + ", College: " + Student.college + ", Grade: " + Student.grade);
        System.out.println("Student 1: " + s2.name + ", Age: " + s2.age + ", Roll Number: " + s2.rollNumber + ", College: " + Student.college + ", Grade: " + Student.grade);

        //PI value
        System.out.println("Value of PI: " + s1.PI);

        //final int x = 10; //This is also allowed.

        final int x; //This is also allowed.
        x = 10; //This is also allowed.
        //x=5;//This is not allowed as x is final and can only be assigned once.
        System.out.println("Value of x: " + x);
        //print();

        Random r1 = new Random();
        System.out.println(r1.PI);
        
    }
    // static void print(){
    //     System.out.println("This is a non-static method.");
    // }
}

//why main is static in java?
//The main method is static in Java because it needs to be
//  called by the Java Virtual Machine (JVM) without creating
//  an instance of the class. When a Java program starts, the
//  JVM looks for the main method to begin execution. Since there
//  is no object of the class created at that point, the main
//  method must be static so that it can be invoked directly
//  using the class name.
// Example:


class Student{
    String name;
    int age;
    int rollNumber;
    static String college = "ABC University"; //This is also allowed.
    static int grade;
    // final double PI = 3.14;
    final double PI; //This is also allowed.

    Student(String name, int age, int rollNumber){
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;
        this.PI = 3.14; //This is also allowed.
    }

    //Static block;
    static{
        college = "XYZ University";
        grade = 10;
    }
}

class Random{
    static final double PI = 3.14;

    // static{
    //     PI = 3.14;
    // }
}