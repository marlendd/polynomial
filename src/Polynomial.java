import java.util.HashMap;
import java.util.Map;

public class Polynomial implements PolynomialOperations {
    private Map<Integer, Double> coefficients;

    public Polynomial() {
        coefficients = new HashMap<>();
    }

    public Polynomial(Map<Integer, Double> coefficients) {
        this.coefficients = new HashMap<>(coefficients);
        cleanZeroCoefficients();
    }

    @Override
    public void setCoefficient(int degree, double coefficient) {
        if (coefficient != 0.0) {
            coefficients.put(degree, coefficient);
        } else {
            coefficients.remove(degree);
        }
    }

    @Override
    public double getCoefficient(int degree) {
        return coefficients.getOrDefault(degree, 0.0);
    }

    @Override
    public PolynomialOperations add(PolynomialOperations other) {
        Map<Integer, Double> result = new HashMap<>(this.coefficients);

        for (Map.Entry<Integer, Double> entry : ((Polynomial) other).coefficients.entrySet()) {
            int degree = entry.getKey();
            double coeff = entry.getValue();
            result.put(degree, result.getOrDefault(degree, 0.0) + coeff);
        }

        Polynomial sum = new Polynomial(result);
        sum.cleanZeroCoefficients();
        return sum;
    }

    private void cleanZeroCoefficients() {
        coefficients.entrySet().removeIf(entry -> entry.getValue() == 0.0);
    }

    @Override
    public String toString() {
        if (coefficients.isEmpty()) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (int degree : coefficients.keySet().stream().sorted((a, b) -> b - a).toList()) {
            double coeff = coefficients.get(degree);
            if (coeff == 0.0) continue;
            if (!first && coeff > 0) {
                sb.append(" + ");
            } else if (coeff < 0) {
                sb.append(" - ");
                coeff = -coeff;
            }
            if (degree == 0) {
                sb.append(coeff);
            } else {
                if (coeff != 1.0) {
                    sb.append(coeff);
                }
                sb.append("x");
                if (degree > 1) {
                    sb.append("^").append(degree);
                }
            }
            first = false;
        }
        return sb.toString();
    }
}