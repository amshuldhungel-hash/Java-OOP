// Types of Inheritance
// Simple Inheritance
// Multilevel Inheritance
// Hierarchical Inheritance
// Multiple Inheritance (not supported in java)

public class Types_of_Inheritance {
    public static void main(String[] args){
        ScienceStudent ss = new ScienceStudent();
        ItStudent its = new ItStudent();
        its.submitAssignment();
        ss.submitAssignment();
        ss.markAttendance();
        
    }
}

class Student{
    // String name;
    // int age;

    public void markAttendance(){  //private will bring error because private methods are not inherited
        System.out.println("Attendance marked");
    }
}

class ItStudent extends Student{
    void submitAssignment(){
        System.out.println("Assignment submitted for IT Student");
    }
}

/*  
a --> b --> c
*/

//Hierarchical Inheritance
class ScienceStudent extends Student{
    void submitAssignment(){
        System.out.println("Assignment submitted for Science Student");
    }
}

//Multilevel Inheritance
// class Computing extends ItStudent{
//     public void attendComputing(){
//         System.out.println("Computing class attended");

//     }
// }

/*  
Multilevel Inheritance
Student --> ItStudent --> Computing
*/


/*  
Hierarchical Inheritance
        A
      /   \
     B     C      
*/
