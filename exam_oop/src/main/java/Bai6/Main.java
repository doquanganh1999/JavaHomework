package Bai6;

public class Main {
    public static void main(String[] args) {
        Ticket[] tickets = {
            new AdultTicket(),
            new ChildTicket(),
            new StudentTicket()
        };
        int total = 0;
        for(Ticket ticket : tickets){
            System.out.println(ticket.price());
            total+=ticket.price();
        }
        System.out.println(total);
    }
}
