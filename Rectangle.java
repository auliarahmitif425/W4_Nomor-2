//*****************************************
// Rectangle.java
//
// Represents a rectangle.
//*****************************************
public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double L, double w) {
        super("Rectangle");
        length = L;
        width = w;
    }

    //luas rectangle
    public double area() {
        return length * width;
    }
    public String toString() {
        return super.toString() + " of length " + length + " and width " + width;
    }
}
