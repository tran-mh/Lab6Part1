import java.util.Scanner;

/**
 * This is Part 1 of Lab 6. It will calculate the area 
 * of a triangle based on a base and height from the user.
 * @author Megan Tran
 * @since 3/19/2026
 * @version v1.0
 */
public class Triangle
{
    private String name;
    private double base,height;

    public Triangle(){
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * This method constructs a Triangle object with a 
     * given name, base, and height.
     * @param inName name of triangle
     * @param inBase base of triangle
     * @param inHeight height of triangle
     */
    public Triangle(String inName, double inBase, double inHeight){
        name = inName;
        base = inBase;
        height = inHeight;
    }    

    /**
     * This is the triangle's name.
     * @param newName triangle's name
     */
    public void setName(String newName){
        name = newName;
    }

    /**
     * This is the triangle's base.
     * @param newBase triangle's base
     */
    public void setBase(double newBase){
        base = newBase;
    }

    /**
     * This is the triangle's height.
     * @param newHeight triangle's height
     */
    public void setHeight(double newHeight){
        height = newHeight;
    }

    /**
     * This calculates the area of the traingle.
     * @return triangle's area
     */
    private double getArea(){
        return 0.5*base*height;
    }

    /**
     * This asks the user for the triangle's information.
     */
    public void readInput(){
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("What is the triangle's name: ");
        name = keyboard.nextLine();
        
        System.out.print("What is the triangle's base: ");
        base = keyboard.nextDouble();
        
        System.out.print("What is the triangle's height: \t");
        height = keyboard.nextDouble();
    }
    
    /**
     * This displays the information to the console.
     */
    public void writeOutput(){
        System.out.println("\nTriangle name is: "+ name);
        System.out.println("Triangle base is: " + base);
        System.out.println("Triangle height is: " + height);
        System.out.printf("Triangle area is: %.1f\n", getArea());
    }
}