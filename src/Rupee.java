public class Rupee extends Currency {
    double value = 0.012;

    public Rupee() {
        description = "Indian Rupee";
    }

    public double cost(double c) {
        return c * value;
    }
}
