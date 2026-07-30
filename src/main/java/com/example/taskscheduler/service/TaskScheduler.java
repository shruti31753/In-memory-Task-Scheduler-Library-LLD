package com.example.taskscheduler.service;


import com.example.taskscheduler.model.ScheduledTask;

public interface TaskScheduler {

    void schedule(ScheduledTask task);

    void cancel(String taskId);

    void pause();

    void resume();

    void shutdown();
}