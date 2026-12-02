package com.benbuzi.shiftplanner;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

public class Volunteer {
    private String name;
    private String firstName;
    private List<LocalDate> dates;
    private List<DayOfWeek> weekdays;

    public Volunteer(String name, String firstName) {
        super();
        this.name = name;
        this.firstName = firstName;
    }
}
