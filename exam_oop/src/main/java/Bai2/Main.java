package Bai2;

public class Main {
    public static void main(String[] args) {
        StudentGrade studentGrade = new StudentGrade("Anh");
        System.out.println(studentGrade.updateScore(49));
        System.out.println(studentGrade.isPassed() ? "đạt" : "chưa đạt");
        System.out.println(studentGrade.updateScore(50));
        System.out.println(studentGrade.isPassed() ? "đạt" : "chưa đạt");
        System.out.println(studentGrade.updateScore(105));
        System.out.println(studentGrade.getScore());
    }
}
