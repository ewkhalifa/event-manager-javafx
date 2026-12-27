
package ems;

import java.util.Arrays;

public class EMSCore {
    public Event[] events = new Event[1000];
    public Ticket[] tickets = new Ticket[1000];
    public User[] users = new User[1000];
    public int eventCount = 0;
    public int ticketCount = 0;
    public int userCount = 0;

    public boolean addEvent(Event event) {
        if (eventCount < events.length) {
            events[eventCount++] = event;
            return true;
        } else {
            return false;
        }
    }

    public boolean updateEvent(int index, Event event) {
        if (index >= 0 && index < eventCount) {
            events[index] = event;
            return true;
        } else {
            return false;
        }
    }

    public boolean deleteEvent(int index) {
        if (index >= 0 && index < eventCount) {
            for (int i = index; i < eventCount - 1; i++) {
                events[i] = events[i + 1];
            }
            events[eventCount - 1] = null;
            eventCount--;
            return true;
        } else {
            return false;
        }
    }

    public void showEvents() {
        System.out.println("Events:");
        for (int i = 0; i < eventCount; i++) {
            System.out.println(events[i]);
        }
    }

    public boolean addTicket(Ticket ticket) {
        if (ticketCount < tickets.length) {
            tickets[ticketCount++] = ticket;
            
            return true;
        } else {
            return false;
        }
    }

    public boolean addUser(User user) {
        if (userCount < users.length) {
            users[userCount++] = user;
            return true;
        } else {
            return false;
        }
    }
    
    public boolean updateTicket(int index, Ticket ticket) {
        if (index >= 0 && index < ticketCount) {
            tickets[index] = ticket;
            return true;
        } else {
            return false;
        }
    }

    public boolean deleteTicket(int index) {
        if (index >= 0 && index < ticketCount) {
            for (int i = index; i < ticketCount - 1; i++) {
                tickets[i] = tickets[i + 1];
            }
            tickets[ticketCount - 1] = null;
            ticketCount--;
            return true;
        } else {
            return false;
        }
    }

    public void showTickets() {
        System.out.println("Tickets:");
        for (int i = 0; i < ticketCount; i++) {
            System.out.println(tickets[i]);
        }
    }
    
    public boolean updateUser(int index, User user) {
        if (index >= 0 && index < userCount) {
            users[index] = user;
            return true;
        } else {
            return false;
        }
    }

    public boolean deleteUser(int index) {
        if (index >= 0 && index < userCount) {
            for (int i = index; i < userCount - 1; i++) {
                users[i] = users[i + 1];
            }
            users[userCount - 1] = null;
            userCount--;
            return true;
        } else {
            return false;
        }
    }

    public void showUsers() {
        System.out.println("Users:");
        for (int i = 0; i < userCount; i++) {
            System.out.println(users[i]);
        }
    }
    
    public Event GetEventByTitle(String Title){
        for(int i=0;i<eventCount;i++){
            if(events[i].getTitle().equals(Title))
                return events[i];
        }
        return null;
    }
}

