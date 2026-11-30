class University {
    public University() {
        System.out.println("Welcome to the University!");
        setup();
    }

    private void setup() {
        System.out.println("Setting up university resources.");
    }

    public void startSemester() {
        setup();
        System.out.println("Semester has started.");
    }
}

public class UniversityApp {
    public static void main(String[] args) {
        University uni = new University();
        uni.startSemester();
    }
}
