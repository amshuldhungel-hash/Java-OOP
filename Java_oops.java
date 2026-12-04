/**
 * Java_oops
 */
public class Java_oops {

    public static void main(String [] args){
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Amshul";
        s1.age = 24;
        s1.rollNumber = 101;
        s1.college = "IIC";

        s2.name = "Rakshya";
        s2.age = 23;
        s2.rollNumber = 102;
        s2.college = "Texas";

        s1.markAttendance();
        s2.markAttendance();

        s1.print();
        s2.print();
    }
}

class Student{
    String name;
    int age;
    int rollNumber;
    String college;

    void markAttendance(){
        System.out.println("Attendance marked by "+ name);
    }

    void print(){
        System.out.println(name + age + rollNumber + college);
    }
}

//Java is almost object oriented programming