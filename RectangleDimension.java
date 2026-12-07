public class RectangleDimension {
    public static void main(String[] args){
        //do something
        Rectangle rect = new Rectangle(5.0, 3.0);
        System.out.println("Area: " + rect.getArea());
        System.out.println("Perimeter: " + rect.getPerimeter());
    }
}

// class Rectangle{
//     double length;
//     double width;
//     double area;
//     double perimeter;
    

//     Rectangle(double length, double witdth){
//         this.length = length;
//         this.width = witdth;
//     }

//     Rectangle(double length, double width, double area, double perimeter){
//         this.length = length;
//         this.width = width;
//         this.area = area;
//         this.perimeter = perimeter;
//     }

//     // Getters and Setters of Length and width of Rectangle
//     public double getLength(){
//         return length;
//     }
//     public void setLength(double length){
//         this.length = length;
//     }

//     public double getWidth(){
//         return width;
//     }
//     public void setWidth(double width){
//         this.width = width;
//     }

//     //Getters and Setters of Area and Perimeter of Rectangle
//     public double getArea(){
//         area = length * width;
//         return area;
//     }

//     public void setArea(double area){
//         this.area = area;
//     }

//     public double getPerimeter(){
//         perimeter = 2 * (length + width);
//         return perimeter;
//     }
//     public void setPerimeter(double perimeter){
//         this.perimeter = perimeter;
//     }
    
// }

class Rectangle{
    double length;
    double width;

    Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }

    public double getArea(){
        return length * width;
    }

    public double getPerimeter(){
        return 2 * (length + width);
    }
}
