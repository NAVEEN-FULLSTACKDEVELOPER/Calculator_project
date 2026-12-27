public class Calculator {

    public static void main(String[] args) {

        int a = 100;
        int b = 10;

        System.out.println("Addition: " + (a + b));
        System.out.println("Subtraction: " + (a - b));
        System.out.println("Multiplication: " + (a * b));
        System.out.println("Division: " + (a / b));

        // Newly added functionalities
        System.out.println("Modulus: " + (a % b));
        System.out.println("Square: " + (a * a));
    }
}