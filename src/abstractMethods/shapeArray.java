package abstractMethods;

public class shapeArray {

	public static void main(String[] args) {
		// Instantiate objects of different shape classes
		Sphere sphere = new Sphere(6.5);
		Cylinder cylinder = new Cylinder(3.0, 7.0);
		Cone cone = new Cone(4.3, 6.4);
		
		// Store objects in an array
		Shape[] shapeArray = {sphere, cylinder, cone};
		
		// Loop through array and print out toString() for each shape
		for (Shape shape : shapeArray) {
			System.out.println(shape.toString());
		}
	}

}
