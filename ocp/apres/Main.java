package ocp.apres;

public class Main {
    public static void main(String[] args) {
        AreaCalculator2 calculator = new AreaCalculator2();

        Shape rectangle = new Rectangle(5, 4);
        Shape circle = new Circle(3);

        System.out.println("Aire du rectangle : " + calculator.calculateArea(rectangle));
        System.out.println("Aire du cercle : " + calculator.calculateArea(circle));
    }
}
