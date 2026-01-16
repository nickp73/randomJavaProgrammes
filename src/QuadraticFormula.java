import java.util.Scanner;

public class QuadraticFormula {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        double b = scanner.nextDouble();
        double c = scanner.nextDouble();

        double discriminant = b * b - 4.0 * c;

        double d = Math.sqrt(discriminant);

        System.out.println((-b + d) / 2.0);
        System.out.println((-b - d) / 2.0);

        scanner.close();

    }
}
