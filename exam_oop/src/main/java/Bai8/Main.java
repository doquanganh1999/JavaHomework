package Bai8;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Rectangle("Hinh chu nhat", 4, 3),
            new Circle("Hinh tron", 2)
        };
        for(Shape shape : shapes){
            System.out.println(shape.getName());
            System.out.printf(Locale.US,"%.2f%n", shape.area());
        }
    }
}
