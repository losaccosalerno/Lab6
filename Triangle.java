import java.util.Scanner;
/**
 * This program will give you the area of a triangle using its base times height.
 * 
 * @author Lorence Sacco-Salerno
 * @version 6.0.1.26
 * @since March 16, 2026
 */
public class Triangle{
    //Field Vars
    private String name;
    private double base;
    private double height;

    //Constructors
    public Triangle(){ //no-arg constructor
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    public Triangle(String inName, double inBase, double inHeight) {
        name = inName;
        base = inBase;
        height = inHeight;
    }

        public void setName(String inName) {
        name = inName;
    }

    public void setBase(double inBase) {
        base = inBase;
    }

    public void setHeight(double inHeight) {
        height = inHeight;
    }

    public void writeOutput(){
        System.out.println("Triangle name is: " + name);
        System.out.println("Triangle base: " + base);
        System.out.println("Triangle height: " + height);
        System.out.printf("The area is %.1f%n", getArea());
    }

    public void readInput(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter Triangle name: ");
        name = keyboard.next();
        System.out.print("Enter Triangle base: ");
        base = keyboard.nextDouble();
        System.out.print("Enter Triangle height: ");
        height = keyboard.nextDouble();
    }

    private double getArea(){
        return (base * height * 0.5);
    }
}//end Triangle class