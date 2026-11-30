class UniversityMember {
    void participate() {
        System.out.println("University member participating in an event.");
    }
}

class Professor extends UniversityMember {
    @Override
    void participate() {
        System.out.println("Professor giving a lecture.");
    }
}
class Student extends UniversityMember {
    @Override
    void participate() {
        System.out.println("Student attending a lecture.");
    }
}

public class UniversityEvent {
    public static void main(String[] args) {
        UniversityMember member = getUniversityMember();
        member.participate();
    }

    static UniversityMember getUniversityMember() {
        // Returns a Student or Professor randomly
        return Math.random() > 0.5 ? new Professor() : new Student();
    }
}
