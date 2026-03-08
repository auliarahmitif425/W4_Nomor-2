//*****************************************
// Shape.java
//
// Abstract class that represents a shape.
//*****************************************
public abstract class Shape {
    protected String shapeName; //name of the shape

    //construstor
    public Shape (String name){
        shapeName = name;
    }

    //abstract method untuk menghitung luas
    public abstract double area();

    public String toString() {
        return shapeName;
    }
}