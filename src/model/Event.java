// src/model/Event.java
package model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Event {
    private final String id; // id único
    private String title;
    private String date; // sencillo: "2025-09-20" (puedes usar LocalDate)
    private String location;
    private List<Guest> guests = new ArrayList<>();

    public Event(String title, String date, String location) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.date = date;
        this.location = location;
    }

    // getters y setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String t) { this.title = t; }
    public String getDate() { return date; }
    public void setDate(String d) { this.date = d; }
    public String getLocation() { return location; }
    public void setLocation(String l) { this.location = l; }
    public List<Guest> getGuests() { return guests; }

    public void addGuest(Guest g) { guests.add(g); }
    public void removeGuest(Guest g) { guests.remove(g); }
}

feat(model): add Event class
