package abstractMethods;


public class Sphere extends Shape {
	
	// Attribute
	private double radius;
	
	// Constructor
	public Sphere(double radius) {
		this.radius = radius;
	}
	
	// Overriding abstract method surface area from Shape
	@Override
	public double surfaceArea() {
		// Calculate and return surface area of sphere
		// Surface area = 4pi * r^2
		return (4.0 * Math.PI * radius * radius);
	}
	
	// Overriding abstract method for Volume from Sphere
	@Override
	public double volume() {
		// Calculate and return volume of Sphere
		// Volume Sphere = 4/3 * Pi * r^3
		return ((4.0/3.0) * Math.PI * radius * radius * radius);
	}
	
	// Overriding abstract method for outputting calculations, toString
	@Override
	public String toString() {
	// Output volume and surface area with shape name
		return "Sphere: Surface Area = " + String.format("%.2f", surfaceArea()) + ", Volume = " + String.format("%.2f", volume());
	}
}
