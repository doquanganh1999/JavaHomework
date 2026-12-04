package Bai3;

public class Book {
    private String title;
    private boolean borrowed;
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public boolean isBorrowed() {
        return borrowed;
    }
    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }
    public Book() {
        this.title = "Unknown Title";
        this.borrowed = false;
    }
    public Book(String title) {
        this.title = title;
        this.borrowed = false;
    }

    public boolean borrow(){
        if(isBorrowed()) return false;
        else{
            setBorrowed(true);
            return true;
        }
    }

    public boolean returnBook(){
        if(!isBorrowed()) return false;
        else{
            setBorrowed(false);
            return true;
        }
    }
}
