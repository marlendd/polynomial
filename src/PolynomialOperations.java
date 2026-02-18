public interface PolynomialOperations {
    void setCoefficient(int degree, double coefficient);
    double getCoefficient(int degree);
    PolynomialOperations add(PolynomialOperations other);
    String toString();
}