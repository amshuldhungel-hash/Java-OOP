public class Inheritence {
    public static void main(String[] args){
        ItStudent its = new ItStudent();
        its.submitAssignment();

        Student s1 = new Student();
        s1.markAttendance();
        //s1.submitAssignment(); // This will give an error because submitAssignment() is not defined in Student class

    }
}

/*
parent (Superclass) --> chile (subclass)
*/

class Student{
    // String name;
    // int age;

    // public Student(){
    //     this.name = "John";
    //     this.age = 20;
    // }

    // public String getName(){
    //     return this.name;
    // }

    // public int getAge(){
    //     return this.age;
    // }

    public void markAttendance(){  //private will bring error because private methods are not inherited
        System.out.println("Attendance marked");
    }
}

class ItStudent extends Student{
    void submitAssignment(){
        System.out.println("Assignment submitted");
    }
}