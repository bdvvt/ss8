package example.btvn4;

public class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(3, 4);
        Rectangle r2 = new Rectangle(5, 2);
        Rectangle r3 = new Rectangle(4.5, 3.5);

        System.out.println("Rectangle 1: " + r1);
        System.out.println("Rectangle 2: " + r2);
        System.out.println("Rectangle 3: " + r3);

        Rectangle maxRect = r1;

        if (r2.getArea() > maxRect.getArea()) {
            maxRect = r2;
        }

        if (r3.getArea() > maxRect.getArea()) {
            maxRect = r3;
        }

        System.out.println("\nLargest area = " + maxRect.getArea() + " (" + maxRect + ")");
    }
}

