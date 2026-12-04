package Bai3;

public class Main {
    public static void main(String[] args) {
        Book book = new Book();
        System.out.println(book.borrow());
        System.out.println(book.borrow());
        System.out.println(book.returnBook());
        System.out.println(book.returnBook());
        System.out.println(book.isBorrowed());
    }
}
