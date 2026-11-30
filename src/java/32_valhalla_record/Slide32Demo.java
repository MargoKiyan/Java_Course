// Демонстраційний адаптер; оригінал у src/listings.

public class Slide32Demo {

    public static void main(String[] args) throws Throwable {
Point3D a = new Point3D(1, 2, 3);
Point3D b = new Point3D(1, 2, 3);
System.out.println(a);
System.out.println("equals=" + a.equals(b));
System.out.println("identity=" + (a == b));
    }
}
