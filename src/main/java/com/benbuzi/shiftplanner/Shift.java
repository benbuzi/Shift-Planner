package com.benbuzi.shiftplanner;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Shift {
    private ArrayList<Volunteer> volunteers;
    private LocalDate date;
    private DayOfWeek weekday;
    private LocalTime start;
    private LocalTime end;
    private final int maxCapacity;
    private int currentCapacity;

    public Shift (LocalDate date, DayOfWeek weekday, LocalTime start, LocalTime end, int maxCapacity, int currentCapacity){
        super();
        this.date = date;
        this.weekday = weekday;
        this.volunteers = new ArrayList<>();
        this.start = start;
        this.end = end;
        this.maxCapacity = maxCapacity;
        this.currentCapacity = currentCapacity;
    }

    void addVolunteer (Volunteer v, ArrayList<Volunteer> vl) {
        if (currentCapacity != maxCapacity) {
            vl.add(v);
            currentCapacity++;
        }
    }

    void removeVolunteer (Volunteer v, ArrayList<Volunteer> vl) {
        if (vl.contains(v)){
            vl.remove(v);
            currentCapacity--;
        }
    }
}