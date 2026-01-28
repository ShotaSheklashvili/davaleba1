public class Dollar extends Currency {
    double value = 1.0;

    public Dollar() {
        description = "US Dollar";
    }

    public double cost(double c) {
        return c * value;
    }
}
