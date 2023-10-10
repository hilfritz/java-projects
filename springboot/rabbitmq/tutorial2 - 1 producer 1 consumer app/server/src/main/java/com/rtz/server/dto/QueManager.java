package com.rtz.server.dto;

import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.HashMap;
import java.util.Queue;

@Component
public class QueManager {
    public HashMap<String, Date> draftQueues = new HashMap<String, Date>();
    public HashMap<String, Date> waitingQueues = new HashMap<String, Date>();
    public HashMap<String, Date> progressQueues = new HashMap<String, Date>();
    public HashMap<String, Date> doneQueues = new HashMap<String, Date>();

    public void clear(){
        draftQueues.clear();
        waitingQueues.clear();
        progressQueues.clear();
        doneQueues.clear();
    }


}
