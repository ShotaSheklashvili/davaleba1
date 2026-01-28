import java.util.List;

public class University {
    private static University instance;
    String name;
    boolean isState;
    List<String> faculties;

    private University(String name, boolean isState, List<String> faculties) {
        this.name = name;
        this.isState = isState;
        this.faculties = faculties;
    }

    public static University getInstance(String name, boolean isState, List<String> faculties) {
        if (instance == null) {
            instance = new University(name, isState, faculties);
        }
        return instance;
    }
}
