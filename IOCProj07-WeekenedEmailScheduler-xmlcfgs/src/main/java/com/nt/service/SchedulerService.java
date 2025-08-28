package com.nt.service;

import java.time.DayOfWeek;
import java.time.LocalDate;

public class SchedulerService {
    public String getDay() {
        // Example: "Monday", "Friday"
        DayOfWeek day = LocalDate.now().getDayOfWeek();
        return day.toString().substring(0, 1).toUpperCase() + day.toString().substring(1).toLowerCase();
    }
}
