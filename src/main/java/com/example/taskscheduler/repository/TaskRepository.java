package com.example.taskscheduler.repository;

import com.example.taskscheduler.exception.DuplicateTaskException;
import com.example.taskscheduler.exception.TaskNotFoundException;
import com.example.taskscheduler.model.ScheduledTask;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class TaskRepository {

    private final ConcurrentHashMap<String, ScheduledTask> taskMap =
            new ConcurrentHashMap<>();

    public void addTask(ScheduledTask task) {

        if (taskMap.putIfAbsent(task.getTaskId(), task) != null) {
            throw new DuplicateTaskException(
                    "Task already exists : " + task.getTaskId());
        }
    }

    public ScheduledTask getTask(String taskId) {

        ScheduledTask task = taskMap.get(taskId);

        if (task == null) {
            throw new TaskNotFoundException(
                    "Task not found : " + taskId);
        }

        return task;
    }

    public void removeTask(String taskId) {

        if (taskMap.remove(taskId) == null) {
            throw new TaskNotFoundException(
                    "Task not found : " + taskId);
        }
    }

    public boolean contains(String taskId) {
        return taskMap.containsKey(taskId);
    }

    public Collection<ScheduledTask> getAllTasks() {
        return taskMap.values();
    }
}