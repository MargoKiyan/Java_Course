interface EventParticipant {
    void performRole();
}

class Professor implements EventParticipant {
    @Override
    public void performRole() {
        System.out.println("Professor is presenting.");
    }
}

class Student implements EventParticipant {
    @Override
    public void performRole() {
        System.out.println("Student is listening.");
    }
}

public class UniversityConference {
    public static void main(String[] args) {
        EventParticipant participant = new Professor();
        participant.performRole();
        
        participant = new Student();
        participant.performRole();
    }
}
