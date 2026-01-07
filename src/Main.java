public class Main {
    public static void main(String[] args) {

        Forma[] formas = {
                new Circle(5),
                new Square(4),
                new Rectangle(3, 6),
                new Triangle(3, 4, 5),
                new Pentagon(6)
        };

        for (Forma f : formas) {
            System.out.println("Perimeter = " + f.getPerimeter());
        }
    }
}
