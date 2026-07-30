package com.example.taskscheduler.model;


import java.util.concurrent.Delayed;
import java.util.concurrent.TimeUnit;

public class ScheduledTask implements Delayed {

    private final String taskId;
    private final Runnable task;
    private long executionTime;
    private final long interval;
    private final ScheduleType scheduleType;

    private volatile TaskStatus status;

    public ScheduledTask(String taskId,
                         Runnable task,
                         long executionTime,
                         long interval,
                         ScheduleType scheduleType) {

        this.taskId = taskId;
        this.task = task;
        this.executionTime = executionTime;
        this.interval = interval;
        this.scheduleType = scheduleType;
        this.status = TaskStatus.SCHEDULED;
    }

    public String getTaskId() {
        return taskId;
    }

    public Runnable getTask() {
        return task;
    }

    public long getExecutionTime() {
        return executionTime;
    }

    public void setExecutionTime(long executionTime) {
        this.executionTime = executionTime;
    }

    public long getInterval() {
        return interval;
    }

    public ScheduleType getScheduleType() {
        return scheduleType;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }


    @Override
    public long getDelay(TimeUnit unit) {
        long delay = executionTime - System.currentTimeMillis();
        return unit.convert(delay, TimeUnit.MILLISECONDS);
    }


    @Override
    public int compareTo(Delayed other) {
        ScheduledTask task = (ScheduledTask) other;
        return Long.compare(this.executionTime, task.executionTime);
    }

    @Override
    public String toString() {
        return "ScheduledTask{" +
                "taskId='" + taskId + '\'' +
                ", executionTime=" + executionTime +
                ", interval=" + interval +
                ", scheduleType=" + scheduleType +
                ", status=" + status +
                '}';
    }
}