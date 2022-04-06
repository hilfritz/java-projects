package com.example.demo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class HandlingSMSSendingTask implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(HandlingSMSSendingTask.class);
    String threadId = null;
    String parentThreadUUID = null;
    @Override
    public void run() {
        //DO LONG WORK HERE
        logger.info("[parent-thread-uuid: "+parentThreadUUID+"] [parent-thread-id: "+threadId+"] HandlingSMSSendingTask: run");

    }


    public void setParentThreadId(String threadId) {
        this.threadId = threadId;
    }

    public String getParentThreadUUID() {
        return parentThreadUUID;
    }

    public void setParentThreadUUID(String parentThreadUUID) {
        this.parentThreadUUID = parentThreadUUID;
    }
}