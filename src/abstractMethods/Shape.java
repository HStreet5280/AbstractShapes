package abstractMethods;

// Defining the shape abstract class
public abstract class Shape {
	
	// Abstract method for surface area calc
	public abstract double surfaceArea();
	
	// Abstract method for volume calc
	public abstract double volume();
	
	// Abstract method for output of volume and surface area
	public abstract String toString();
}
