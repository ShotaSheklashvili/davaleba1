import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        University uni = University.getInstance(
                "TSU",
                true,
                Arrays.asList("CS", "Math")
        );

        Student s = new Student(
                "Giorgi",
                "Beridze",
                "12345",
                20,
                uni
        );
        s.printInfo();

        EmployeeFactory factory = new EmployeeFactory();
        Employee fullTimeEmployee = factory.getEmployee(true);
        Employee partTimeEmployee = factory.getEmployee(false);

        System.out.println(fullTimeEmployee.getSalary());
        System.out.println(partTimeEmployee.getSalary());

        Device tv = new Tv();
        AdvancedRemote advancedRemote = new AdvancedRemote(tv);
        advancedRemote.mute();
        tv.printStatus();

        Device radio = new Radio();
        BasicRemote basicRemote = new BasicRemote(radio);
        basicRemote.volumeUp();
        radio.printStatus();

        Currency rupee = new Rupee();
        Currency dollar = new Dollar();
        Currency usdDecorated = new USDDecorator(dollar);

        System.out.println(rupee.getCurrencyDescription());
        System.out.println(dollar.getCurrencyDescription());
        System.out.println(usdDecorated.getCurrencyDescription());

        Subscriber sub1 = new Subscriber("Nika");
        Subscriber sub2 = new Subscriber("Luka");

        Blog blog = new Blog();
        blog.addSubscriber(sub1);
        blog.addSubscriber(sub2);
        blog.setArticle("New Java Article");
    }
}
