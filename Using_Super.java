public class Using_Super {
    public static void main(String[] args){
        ItStudent its = new ItStudent("John Doe", 20, 2, "IIC");
        its.print();
        
    }
}

class Student{
    String name;
    int age;
    int rollNo;

    Student(){}

    Student(String name, int age, int rollNo){
        this.name = name;
        this.age = age;
        this.rollNo = rollNo;
    }

    void print(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
    }
}

class ItStudent extends Student{
    String college;

    public ItStudent(String name, int age, int rollNo, String college) {
        super(name, age, rollNo);
        this.college = college;
    }

    @Override
    void print(){
        super.print();
        System.out.println("College: " + college);
    }
}

// public class Using_Super{
//     public static void main(String[] args){
//         System.out.println("Hello world");
//     }
// }
