public class Student {
    String name;
    String surname;
    String personalId;
    int age;
    University university;

    public Student(String name, String surname, String personalId, int age, University university) {
        this.name = name;
        this.surname = surname;
        this.personalId = personalId;
        this.age = age;
        this.university = university;
    }

    public void printInfo() {
        System.out.println(name + " " + surname + ", Age: " + age);
        System.out.println("University: " + university.name);
        System.out.println("Faculties: " + university.faculties);
    }
}
