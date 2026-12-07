// Call by reference --> There is no call by 
// reference in Java. Java is always call by value. 
// However, when we pass an object to a method, the 
// reference to the object is passed by value. This 
// means that the method receives a copy of the 
// reference to the object, not the actual object 
// itself. As a result, changes made to the object's 
// fields within the method will affect the original 
// object, but reassigning the reference itself will 
// not affect the original reference.

public class CallByValue_vs_Reference {
    public static void main(String[] args) {
        Random r1 = new Random(10, 20);
        Random r2 = new Random(r1);
        System.out.println("r1.x: " + r1.x + ", r1.y: " + r1.y);
        System.out.println("r2.x: " + r2.x + ", r2.y: " + r2.y);

        addTen(r1);
        System.out.println("After addTen(r1):" + 
                           "\nr1.x: " + r1.x + ", r1.y: " + r1.y);
    }
    static void addTen(Random r){
        r.x = r.x + 10;
        r.y = r.y + 10;
        
    }
}

class Random{
    int x;
    int y;
    Random(int x, int y){
        this.x = x;
        this.y = y;
    }

    Random(Random r){
        this.x = r.x;
        this.y = r.y;
    }
}
