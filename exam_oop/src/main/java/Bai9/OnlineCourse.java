package Bai9;

public class OnlineCourse extends Course{

    public OnlineCourse(String name, int sessionsCount) {
        super(name, sessionsCount);
    }

    @Override
    public int feePerSession() {
        return 100000;
    }

}
