package com.example.taskscheduler.strategy;



import com.example.taskscheduler.model.ScheduledTask;
import org.springframework.stereotype.Component;

@Component
public class OneTimeStrategy implements ScheduleStrategy {

    @Override
    public long nextExecutionTime(ScheduledTask task) {

        return -1;
    }
}