package Bai9;

public class LabCourse extends Course{

    public LabCourse(String name, int sessionsCount) {
        super(name, sessionsCount);
    }

    @Override
    public int feePerSession() {
        return 180000;
    }

}
