package com.example.taskscheduler.service;


import com.example.taskscheduler.model.ScheduledTask;
import com.example.taskscheduler.model.TaskStatus;
import org.springframework.stereotype.Service;


@Service
public class WorkerService {


    public void execute(ScheduledTask scheduledTask) {

        try {

            scheduledTask.setStatus(TaskStatus.RUNNING);

            scheduledTask.getTask().run();

            scheduledTask.setStatus(TaskStatus.COMPLETED);

        } catch (Exception e) {

            scheduledTask.setStatus(TaskStatus.FAILED);

            System.out.println(
                    "Task failed : "
                            + scheduledTask.getTaskId()
                            + " reason : "
                            + e.getMessage()
            );
        }
    }
}