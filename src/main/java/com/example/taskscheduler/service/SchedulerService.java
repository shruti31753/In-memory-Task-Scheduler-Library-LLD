package com.example.taskscheduler.service;



import com.example.taskscheduler.exception.SchedulerStoppedException;
import com.example.taskscheduler.model.ScheduleType;
import com.example.taskscheduler.model.ScheduledTask;
import com.example.taskscheduler.model.TaskStatus;
import com.example.taskscheduler.repository.TaskRepository;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

import java.util.concurrent.*;


@Service
public class SchedulerService implements TaskScheduler {


    private final DelayQueue<ScheduledTask> queue =
            new DelayQueue<>();


    private final ExecutorService executor =
            Executors.newFixedThreadPool(5);


    private final TaskRepository repository;

    private final WorkerService workerService;


    private volatile boolean running = true;

    private volatile boolean paused = false;



    public SchedulerService(TaskRepository repository,
                            WorkerService workerService) {

        this.repository = repository;
        this.workerService = workerService;
    }



    @PostConstruct
    public void startScheduler() {

        Thread schedulerThread =
                new Thread(() -> {

                    while (running) {

                        try {

                            if(paused){
                                Thread.sleep(500);
                                continue;
                            }


                            ScheduledTask task =
                                    queue.take();


                            executor.submit(() ->
                                    workerService.execute(task)
                            );


                            reschedule(task);


                        }
                        catch(Exception e){

                            if(running)
                                e.printStackTrace();
                        }
                    }

                });


        schedulerThread.start();
    }



    @Override
    public void schedule(ScheduledTask task) {


        if(!running)
            throw new SchedulerStoppedException(
                    "Scheduler is stopped");


        repository.addTask(task);

        queue.offer(task);
    }




    private void reschedule(ScheduledTask task){


        if(task.getScheduleType()
                == ScheduleType.FIXED_RATE){


            task.setStatus(TaskStatus.SCHEDULED);


            task.setExecutionTime(
                    task.getExecutionTime()
                            + task.getInterval()
            );


            queue.offer(task);

        }

    }



    @Override
    public void cancel(String taskId){

        ScheduledTask task =
                repository.getTask(taskId);


        task.setStatus(TaskStatus.CANCELLED);

        repository.removeTask(taskId);

    }




    @Override
    public void pause(){

        paused = true;
    }



    @Override
    public void resume(){

        paused = false;
    }



    @Override
    @PreDestroy
    public void shutdown(){

        running = false;

        executor.shutdown();

    }

}