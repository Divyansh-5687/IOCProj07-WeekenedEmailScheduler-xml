package com.nt.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.nt.scheduler.WeekendEmailScheduler;

public class Test {
    public static void main(String[] args) {
        ApplicationContext ctx =
                new ClassPathXmlApplicationContext("com/nt/cfgs/ApplicationContext.xml");

        WeekendEmailScheduler scheduler = ctx.getBean("weekendEmailScheduler", WeekendEmailScheduler.class);
        scheduler.processSchedule();
    }
}
