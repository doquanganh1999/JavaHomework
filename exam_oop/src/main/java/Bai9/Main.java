package Bai9;

public class Main {
    public static void main(String[] args) {
        Course[] courses = {
            new OnlineCourse("Online", 3),
            new LabCourse("Lab", 2)
        };
        int sum = 0;
        for (Course course : courses) {
            System.out.println(course.totalFee());
            sum+=course.totalFee();
        }
        System.out.println(sum);
        Course e = new OnlineCourse("OE", 0);
    }
}
