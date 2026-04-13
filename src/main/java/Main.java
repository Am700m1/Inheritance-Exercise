public class Main {
    static void main() {
        Shape shape1 = new Shape();
        Shape shape2 = new Shape("blue", false);

        System.out.println("    ****** Shape Class test ******");
        System.out.println("\nshape1: ");
        System.out.println(shape1.getColor());
        System.out.println(shape1.isFilled());
        System.out.println(shape1);
        System.out.println("\nshape2: ");
        System.out.println(shape2.getColor());
        System.out.println(shape2.isFilled());
        System.out.println(shape2);

        System.out.println("Trying setting color and filled");

        shape1.setColor("Purple");
        shape1.setFilled(false);
        System.out.println(shape1);

        shape2.setColor("Red");
        shape2.setFilled(true);
        System.out.println(shape2);

        Circle circle1 = new Circle();
        Circle circle2 = new Circle(10);
        Circle circle3 = new Circle("Blue", true, 10);
        System.out.println("    ****** Circle Class test ******");
        System.out.println("\nCircle1: ");
        System.out.println(circle1.getRadius());
        System.out.println(circle1.getArea());
        System.out.println(circle1.getPerimeter());
        System.out.println(circle1.getColor());
        System.out.println(circle1.isFilled());
        System.out.println(circle1);

        System.out.println("\nCircle2: ");
        System.out.println(circle2.getRadius());
        System.out.println(circle2.getArea());
        System.out.println(circle2.getPerimeter());
        System.out.println(circle2.getColor());
        System.out.println(circle2.isFilled());
        System.out.println(circle2);

        System.out.println("\nCircle3: ");
        System.out.println(circle3.getRadius());
        System.out.println(circle3.getArea());
        System.out.println(circle3.getPerimeter());
        System.out.println(circle3.getColor());
        System.out.println(circle3.isFilled());
        System.out.println(circle3);

        System.out.println("\nCircle3 after setting a radius: ");
        circle3.setRadius(15);
        System.out.println(circle3.getRadius());
        System.out.println(circle3.getArea());
        System.out.println(circle3.getPerimeter());
        System.out.println(circle3.getColor());
        System.out.println(circle3.isFilled());
        System.out.println(circle3);

        Rectangle rect1 = new Rectangle();
        Rectangle rect2 = new Rectangle(5, 10);
        Rectangle rect3 = new Rectangle(5,10,"Black", false);
        System.out.println("\n    ****** Rectangle Class test ******");
        System.out.println("\nRectangle1: ");
        System.out.println(rect1.getWidth());
        System.out.println(rect1.getLength());
        System.out.println(rect1.getArea());
        System.out.println(rect1.getPerimeter());
        System.out.println(rect1.getColor());
        System.out.println(rect1.isFilled());
        System.out.println(rect1);

        System.out.println("\nRectangle2: ");
        System.out.println(rect2.getWidth());
        System.out.println(rect2.getLength());
        System.out.println(rect2.getArea());
        System.out.println(rect2.getPerimeter());
        System.out.println(rect2.getColor());
        System.out.println(rect2.isFilled());
        System.out.println(rect2);

        System.out.println("\nRectangle3: ");
        System.out.println(rect3.getWidth());
        System.out.println(rect3.getLength());
        System.out.println(rect3.getArea());
        System.out.println(rect3.getPerimeter());
        System.out.println(rect3.getColor());
        System.out.println(rect3.isFilled());
        System.out.println(rect3);

        System.out.println("\nRectangle3 after setting width and length: ");
        rect3.setWidth(7);
        rect3.setLength(8);
        System.out.println(rect3.getWidth());
        System.out.println(rect3.getLength());
        System.out.println(rect3.getArea());
        System.out.println(rect3.getPerimeter());
        System.out.println(rect3.getColor());
        System.out.println(rect3.isFilled());
        System.out.println(rect3);

        Square square1 = new Square();
        Square square2 = new Square(10);
        Square square3 = new Square(10, "Pink", true);
        System.out.println("\n    ****** Square Class test ******");

        System.out.println("\nSquare1: ");
        System.out.println(square1.getSide());
        System.out.println(square1.getArea());
        System.out.println(square1.getPerimeter());
        System.out.println(square1.getColor());
        System.out.println(square1.isFilled());
        System.out.println(square1);

        System.out.println("\nSquare2: ");
        System.out.println(square2.getSide());
        System.out.println(square2.getArea());
        System.out.println(square2.getPerimeter());
        System.out.println(square2.getColor());
        System.out.println(square2.isFilled());
        System.out.println(square2);

        System.out.println("\nSquare3: ");
        System.out.println(square3.getSide());
        System.out.println(square3.getArea());
        System.out.println(square3.getPerimeter());
        System.out.println(square3.getColor());
        System.out.println(square3.isFilled());
        System.out.println(square3);


        System.out.println("\nSquare3 after setting a side: ");
        square3.setSide(5);
        System.out.println(square3.getSide());
        System.out.println(square3.getArea());
        System.out.println(square3.getPerimeter());
        System.out.println(square3.getColor());
        System.out.println(square3.isFilled());
        System.out.println(square3);
    }
}
