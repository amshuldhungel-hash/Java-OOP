public class Book_repository {
    public static void main(String[] args){
        Book b = new Book("Java Basics", "James Gosling", 45.0);
        b.setPrice(-10);
        System.out.println(b.title);
        System.out.println(b.author);
        System.out.println(b.price);

    }
    
}

class Book{
    String title;
    String author;
    double price;

    Book(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;

    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    public String getAuthor(){
        return author;
    }
    public void setAuthor(String author){
        this.author = author;
    }

    public double getPrice(){
        return price;
    }

    public void setPrice(double price){
        if(price < 0){
            System.out.println("Invalid price. Price not changed. Current price: " + this.price);
        }else{
            this.price = price;
        }
    }


}
