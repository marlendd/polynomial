public class PolynomialTest {
    public static void main(String[] args) {
        // 3x^2 + 2x + 1
        PolynomialOperations p1 = new Polynomial();
        p1.setCoefficient(2, 3.0);
        p1.setCoefficient(1, 2.0);
        p1.setCoefficient(0, 1.0);

        // x^2 - 2x + 3
        PolynomialOperations p2 = new Polynomial();
        p2.setCoefficient(2, 1.0);
        p2.setCoefficient(1, -2.0);
        p2.setCoefficient(0, 3.0);

        // p1 + p2 = 4x^2 + 4
        PolynomialOperations sum = p1.add(p2);

        System.out.println("p1 = " + p1);
        System.out.println("p2 = " + p2);
        System.out.println("p1 + p2 = " + sum);
    }
}