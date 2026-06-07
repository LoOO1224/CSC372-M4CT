public class ShapeArray {
    public static void main(String[] args) {
        Shape sphere = new Sphere(8.0);
        Shape cylinder = new Cylinder(6.0, 12.0);
        Shape cone = new Cone(5.0, 9.0);

        Shape[] shapeArray = { sphere, cylinder, cone };

        System.out.println("===== Shape Array Output =====\n");

        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
        }
    }
}