package com.example.taskscheduler.strategy;



import com.example.taskscheduler.model.ScheduledTask;

public interface ScheduleStrategy {

    long nextExecutionTime(ScheduledTask task);

}