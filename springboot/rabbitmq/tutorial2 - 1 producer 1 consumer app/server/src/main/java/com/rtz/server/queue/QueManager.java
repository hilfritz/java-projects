package com.rtz.server.queue;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.*;


@Service
public class QueManager {
    private Date runTime = null;

    public  List<QueueItem> draftQueueItems = new  ArrayList<QueueItem>();
    public  List<QueueItem> waitingQueueItems = new  ArrayList<QueueItem>();
    public  List<QueueItem> progressQueueItems = new  ArrayList<QueueItem>();
    public List<QueueItem> doneQueueItems = new  ArrayList<QueueItem>();



    QueManager(){
        runTime = new Date();
    }

    public void run(){
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {

            }
        };

        // Schedule the task to run every 10 seconds (adjust as needed)
        timer.scheduleAtFixedRate(task, 0, 10000);
    }


    public void clear(){
        draftQueueItems.clear();
        waitingQueueItems.clear();
        progressQueueItems.clear();
        doneQueueItems.clear();
    }

    public String generateId(){
        return UUID.randomUUID().toString();
    }

    public boolean isInside(QueueItem queueItem, List<QueueItem> list){
        if (list==null)
            return false;
        if (list.isEmpty())
            return false;
        for (QueueItem item : list) {
            if (item.getId().equals(queueItem.getId()) &&
                    item.getQueueNumber().equals(queueItem.getQueueNumber()) &&
                    item.getDate().equals(queueItem.getDate())) {
                return true; // Item with matching id, queueNumber, and date found
            }
        }
        return false; // Item not found
    }

    public Date getRunTime() {
        return runTime;
    }

    public void setRunTime(Date runTime) {
        this.runTime = runTime;
    }
}
