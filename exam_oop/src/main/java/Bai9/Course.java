package Bai9;

public abstract class Course {
    private String name;
    private int sessionsCount;

    public Course(String name, int sessionsCount) {
        this.name = name;
        if (sessionsCount <= 0 || sessionsCount > 30)
            throw new IllegalArgumentException("Số buổi '"+sessionsCount+"' không hợp lệ");
        else
            this.sessionsCount = sessionsCount;
    }

    public abstract int feePerSession();

    public final int totalFee() {
        return feePerSession() * this.sessionsCount;
    }

    public void showInformation() {
        System.out.println("Tên khóa học: " + this.name);
        System.out.println("Số buổi: " + sessionsCount);
        System.out.println("Đơn giá: " + feePerSession());
        System.out.println("Tổng tiền khóa học: " + totalFee());
    }
}
