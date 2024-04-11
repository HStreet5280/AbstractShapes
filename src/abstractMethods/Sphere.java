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
		return (4*Math.PI*radius*radius);
	}
	
	// Overriding abstract method for Volume from Sphere
	@Override
	public double volume() {
		// Calculate and return volume of Sphere
		// Volume Sphere = 4/3 * Pi * r^3
		return ((4/3)*Math.PI*radius*radius*radius);
	}
	
}
