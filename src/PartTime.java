public class PartTime extends Employee {
    int workedDays;
    double dailySalary;

    public PartTime(int workedDays, double dailySalary) {
        this.workedDays = workedDays;
        this.dailySalary = dailySalary;
    }

    public double getSalary() {
        return workedDays * dailySalary;
    }
}
