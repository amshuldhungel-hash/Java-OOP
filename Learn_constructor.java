public class Learn_constructor {
    public static void main(String[] args) {
        // Student s1 =  new Student();
        // System.out.println(s1.name);
        // System.out.println(s1.age);
        // System.out.println(s1.rollNumber);
        // System.out.println(s1.college);

        Student s1 = new Student("Amshul", 23, 101, "IIC");
        System.out.println(s1.name);
        System.out.println(s1.age);
        System.out.println(s1.rollNumber);
        System.out.println(s1.college);
        
    }
}

class Student{
    String name;
    int age;
    int rollNumber;
    String college;

    // Student(){
    //     // name = "Amshul";
    //     // age = 23;
    //     // rollNumber = 10;
    //     // college = "IIC";
    // }

    public Student(String name, int age, int rollNumber, String college) {
        this.name = name;
        this.age = age;
        this.rollNumber = rollNumber;;
        this.college = college;
    }

    
}
