public class EmployeeFactory {
    public Employee getEmployee(Boolean b) {
        if (b) {
            return new FullTime();
        }
        return new PartTime(10, 100);
    }
}
