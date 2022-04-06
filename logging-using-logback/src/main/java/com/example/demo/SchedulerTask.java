package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.sql.Timestamp;
import java.util.UUID;

/**
 * The class that gets called/run for a specific time period
 */
@Component
public class SchedulerTask {
    private static final Logger logger = LoggerFactory.getLogger(SchedulerTask.class);
    @Autowired
    private ApplicationContext applicationContext;
    @Autowired
    private TaskExecutor taskExecutor;
    //fixeddelay
    //The fixedDelay property makes sure that there is a delay of n millisecond between the finish time of an execution of a task and the start time of the next execution of the task.
    //This property is specifically useful when we need to make sure that only one instance of the task runs all the time. For dependent jobs, it is quite helpful.
    //The fixedRate property runs the scheduled task at every n millisecond. It doesn't check for any previous executions of the task.

    //${schedulerFixedInterval} - value is taken from application.properties in resource folder
    //if application.properties is present when running the jar, values from resource folder application.properties is overwritten programatically
    @Scheduled(fixedRateString = "${schedulerFixedInterval}", initialDelay = 10000)
    public void scheduleTaskWithFixedRate() {
        String threadUUID = UUID.randomUUID().toString();
        Timestamp timestamp = new Timestamp(System.currentTimeMillis());
        logger.info("Start Handling sending SMS task wake up: thread-uuid: "+threadUUID);
        handleSubTasks(threadUUID);
        logger.info("End Handling sending SMS task wake up thread-uuid: "+threadUUID);
    }

    public void handleSubTasks(String threadUUID){
        for (int x = 0; x < 3; x++) {
            try{
                Thread.sleep(1000);
            }catch(InterruptedException ex){
                Thread.currentThread().interrupt();
            }
            String threadId = Thread.currentThread().getName();
            HandlingSMSSendingTask sendingTask = applicationContext.getBean(HandlingSMSSendingTask.class);
            sendingTask.setParentThreadUUID(threadUUID);
            sendingTask.setParentThreadId(""+threadId);
            taskExecutor.execute(sendingTask);
        }
    }
}
