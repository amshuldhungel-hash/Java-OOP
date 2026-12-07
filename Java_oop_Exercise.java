public class Java_oop_Exercise{
    public static void main(String[] args){
        Book b = new Book();
        b.price = 10.0;
        b.author = "James Gosling";
        b.title = "Java Basics";

        b.inValid();
        b.print();



    }
}

class Book{
    String title;
    String author;
    double price;
    void inValid(){
        System.out.println("Invalid price");
    }

    void print(){
        System.out.println("Current price " + price);
    }
}