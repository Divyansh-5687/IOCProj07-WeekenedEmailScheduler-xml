package com.nt.scheduler;

import com.nt.service.SchedulerService;

public class WeekendEmailScheduler {

    private SchedulerService schedulerService;

    // Setter injection
    public void setSchedulerService(SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    public void processSchedule() {
        String day = schedulerService.getDay();

        if ("Friday".equalsIgnoreCase(day)) {
            System.out.println("Schedule weekly report email.");
        } else if ("Monday".equalsIgnoreCase(day)) {
            System.out.println("Check weekend system logs.");
        } else {
            System.out.println("Normal weekday operations.");
        }
    }
}
