
package ems;

public class Ticket {
    private Event event;
    private User user;
    public int CountOfTickets; 

    public Ticket(Event event, User user,int CountOfTickets) {
        this.event = event;
        this.user = user;
        this.CountOfTickets = CountOfTickets;
    }

    // Getters and setters
    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}

